package fr.omnilog.omnibase_api.user.repository;

import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.entity.UserClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserClientRepository extends JpaRepository<UserClient, String> {
    @Query("select C.client from UserClient C where C.user.id = ?1 and C.user.deleted = false")
    List<Client> findClients(Long id);
    @Modifying(flushAutomatically = true)
    @Transactional
    @Query(" DELETE UserClient e where e.user.id = :userId and e.client in :listClient ")
    void deleteUserClientByListClient(@Param("userId")  Long  userId, @Param("listClient") List<Client> listClient);

    @Modifying(flushAutomatically = true)
    @Transactional
    @Query(" DELETE UserClient e where e.user.id = :userId  ")
    void deleteUserClientByUserId(@Param("userId")  Long  userId);

    @Query("""
            select count(uc.user.id) from UserClient uc
            where uc.client.id = ?1
            and uc.user.deleted = false
            and uc.user.function.code IN (?2)
            """)
    Long findNumberOfConsultantByClientId(Long id, List<String> functionConsultantCodes);

    @Query("""
    select uc.user from UserClient uc
    where uc.client.id = ?1 
    and uc.user.deleted = false
    and uc.user.function.code IN (?2)
    """)
    List<User> findConsultantByClientId(Long id, List<String> functionConsultantCodes);
}
