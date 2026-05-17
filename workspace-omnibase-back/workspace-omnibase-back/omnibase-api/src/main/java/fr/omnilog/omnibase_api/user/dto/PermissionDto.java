package fr.omnilog.omnibase_api.user.dto;
import fr.omnilog.omnibase_api.user.entity.Permission;
import lombok.Data;

@Data
public class PermissionDto {
    private Long id;
    private String name;
    private Permission permission;
    private Long permissionId;
}
