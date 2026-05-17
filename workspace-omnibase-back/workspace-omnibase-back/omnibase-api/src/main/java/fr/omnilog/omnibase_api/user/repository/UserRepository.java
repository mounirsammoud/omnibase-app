package fr.omnilog.omnibase_api.user.repository;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByDeletedFalseAndFunctionCodeIn(List<String> functionName);

    List<User> findByDeletedFalseAndFunctionNameInOrderByIdDesc(List<String> functionName);
    List<User> findByDeletedFalseAndFunctionCodeNotInOrderByIdDesc(List<String> code);

    @Query(" select e from User e ORDER BY e.id desc ")
    public List<User> findAllByDeletedFalseOrderByIdDesc();

    public Optional<User> findByIdAndDeletedFalse(Long id);
    public Optional<List<User>> findByManagerIdAndDeletedFalse(Long id);

    public Optional<User> findFirstByEmailIgnoreCaseAndDeletedFalseOrderByIdAsc(String email);

    List<User> findByDeletedFalseAndFunctionNameNotIn(List<String> functionName);

    @Query(" select u.address from User u WHERE u.address.id IS NOT NULL ")
    List<Address> findAllAddress();

}
