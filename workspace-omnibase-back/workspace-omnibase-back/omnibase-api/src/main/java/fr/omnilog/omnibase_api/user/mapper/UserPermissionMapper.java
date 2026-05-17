package fr.omnilog.omnibase_api.user.mapper;

import fr.omnilog.omnibase_api.event.entity.Event;
import fr.omnilog.omnibase_api.event.entity.UserEvent;
import fr.omnilog.omnibase_api.user.dto.UserPermissionDto;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.entity.UserPermission;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserPermissionMapper {

    public UserPermissionDto toDto(UserPermission entity) {
        if (entity == null) {
            return null;
        }

        UserPermissionDto dto = new UserPermissionDto();

        if (entity.getCreatedAt() != null) {
            dto.setCreatedAt(DateUtils.parseLocalDateToString(entity.getCreatedAt()));
        }
        if (entity.getUpdatedAt() != null) {
            dto.setUpdatedAt(DateUtils.parseLocalDateToString(entity.getUpdatedAt()));
        }
        dto.setId(entity.getId());

        if (entity.getPermission() != null) {
            Permission permission = entity.getPermission();
            dto.setPermissionId(permission.getId());
            dto.setPermissionName(permission.getName());
            dto.setName(permission.getName());
        }

        if (entity.getUser() != null) {
            User user = entity.getUser();
            dto.setUserId(user.getId());
            dto.setUserFirstName(user.getFirstName());
            dto.setUserLastName(user.getLastName());
            dto.setUserAvatar(user.getAvatar());
        }
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setIsDeleted(entity.getIsDeleted());

        return dto;
    }

    public List<UserPermissionDto> toDtos(List<UserPermission> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public UserPermission toEntity(UserPermissionDto dto, Permission permission, User user) {
        if (dto == null && permission == null && user == null) {
            return null;
        }

        UserPermission userPermission = new UserPermission();

        if (dto != null) {
            userPermission.setId(dto.getId());
            if (dto.getCreatedAt() != null) {
                userPermission.setCreatedAt(DateUtils.parseToLocalDate(dto.getCreatedAt()));
            }
            if (dto.getUpdatedAt() != null) {
                userPermission.setUpdatedAt(DateUtils.parseToLocalDate(dto.getUpdatedAt()));
            }
            if (dto.getCreatedBy() != null) {
                userPermission.setCreatedBy(dto.getCreatedBy());
            }
            if (dto.getUpdatedBy() != null) {
                userPermission.setUpdatedBy(dto.getUpdatedBy());
            }
            if (dto.getIsDeleted() != null) {
                userPermission.setIsDeleted(dto.getIsDeleted());
            }
        }
        userPermission.setPermission(permission);
        userPermission.setUser(user);
        return userPermission;
    }


}
