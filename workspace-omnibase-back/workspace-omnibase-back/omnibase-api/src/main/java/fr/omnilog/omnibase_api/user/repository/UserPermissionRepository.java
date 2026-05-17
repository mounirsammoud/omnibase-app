package fr.omnilog.omnibase_api.user.repository;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.UserPermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface UserPermissionRepository extends JpaRepository<UserPermission,Long> {
  //  List<UserPermission> findByUserIdAndIsDeletedFalse(Long userId);

    @Query("select e.permission from UserPermission e where e.user.id = :userId and e.isDeleted = false ")
    List<Permission> findPermissionByUserId(@Param("userId") Long userId);

    UserPermission findByUserIdAndPermissionIdAndIsDeletedFalse(Long userId, Long permissionId);

    @Modifying(flushAutomatically = true)
    @Transactional
    @Query(" UPDATE UserPermission e SET e.isDeleted = true where e.user.id = :userId")
    void updatePermissionById(@Param("userId") Long userId);
}
