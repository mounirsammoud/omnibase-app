package fr.omnilog.omnibase_api.user.repository;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
    Permission findByName(String name);

    @Query("select p from Permission p where p.id NOT IN ( select up.permission.id from UserPermission up where up.user.id = :userId and up.isDeleted = false ) ")
    List<Permission> findPermissionsWhoseUserHasNot(@Param("userId") Long userId);

    @Query("select p from Permission p where p.id NOT IN :listPerm ")
    List<Permission> findNotUsedPermissions(@Param("listPerm") List<Long> listPerm);
}
