package fr.omnilog.omnibase_api.client.repository;

import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.entity.ClientUser;
import fr.omnilog.omnibase_api.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ClientUserRepository extends JpaRepository<ClientUser, String> {
    @Query("select C.user from ClientUser C where C.client.id = ?1 and C.user.deleted = false")
    List<User> findCommercials(Long id);
    @Query("select count(*) from ClientUser C where C.client.id = ?1 and C.user.function.nameResume <> ?2 and C.user.deleted = false")
    Integer numberOfConsultant(Long id, String function);
    @Modifying(flushAutomatically = true)
    @Transactional
    @Query(" DELETE ClientUser e where e.client.id = :clientId and e.user in :listUser ")
    void deleteUserClientByListUser(@Param("clientId")  Long  clientId, @Param("listUser") List<User> listUser);

    @Query("select e.client from ClientUser e where e.user.id = ?1 and e.client.deleted = false")
    List<Client> findByUserId(Long id);
}
