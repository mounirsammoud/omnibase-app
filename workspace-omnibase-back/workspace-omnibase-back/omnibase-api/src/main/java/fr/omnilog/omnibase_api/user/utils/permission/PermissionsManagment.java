package fr.omnilog.omnibase_api.user.utils.permission;

import fr.omnilog.omnibase_api.user.dto.PermissionDto;
import fr.omnilog.omnibase_api.user.dto.UserCreateDto;
import fr.omnilog.omnibase_api.user.dto.UserPermissionDto;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.service.UserPermissionService;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

public final class PermissionsManagment {
    private PermissionsManagment(){}


    public static void addOrdeletePermission(UserCreateDto userCreateDto, List<PermissionDto> newPermissionDto, List<Permission> currentPermission,
                                       UserPermissionService userPermissionService) {
        //si les rôles de l'utilisateur ont été supprimés
        //Suppression des rôles spécifique supprimés
        removeDeletedPermission(userCreateDto, newPermissionDto, currentPermission,userPermissionService);
        //Création des nouveaux rôles de l'utilisateur
        createNewPermission(userCreateDto, newPermissionDto, currentPermission,userPermissionService);
    }


     static void createNewPermission(UserCreateDto dto, List<PermissionDto> newPermissionDto, List<Permission> currentPermission,
                                     UserPermissionService userPermissionService) {
        List<PermissionDto> permissionDtoToCreate = ObjectUtils.isEmpty(currentPermission) ?
                newPermissionDto :
                newPermissionDto
                        .stream()
                        .filter(newPerm -> currentPermission
                                .stream()
                                .noneMatch(curPerm -> newPerm.getId().equals(curPerm.getId())))
                        .toList();

        List<UserPermissionDto> userPermissionDtoToCreate = new ArrayList<>();
        permissionDtoToCreate.forEach(permissionDto -> {
            UserPermissionDto userPermissionDto = new UserPermissionDto();
            userPermissionDto.setPermissionId(permissionDto.getId());
            userPermissionDto.setUserId(dto.getUserId() != null ? dto.getUserId() : null);
            userPermissionDtoToCreate.add(userPermissionDto);
        });
        userPermissionService.create(userPermissionDtoToCreate);
    }

    public static void removeDeletedPermission(UserCreateDto dto, List<PermissionDto> newPermissionDtos, List<Permission> currentPermissions,
                                         UserPermissionService userPermissionService) {

        if(!ObjectUtils.isEmpty(newPermissionDtos) && !ObjectUtils.isEmpty(currentPermissions)){
            List<Permission> permissionDtoToDelete = currentPermissions
                    .stream()
                    .filter(curPerm-> newPermissionDtos
                            .stream()
                            .noneMatch(newPerm-> newPerm.getId().equals(curPerm.getId())))
                    .toList();

            if(!ObjectUtils.isEmpty(permissionDtoToDelete)){
                List<UserPermissionDto> userPermissionDtoToDelete = new ArrayList<>();
                permissionDtoToDelete.forEach(permissionDto -> {
                    UserPermissionDto userPermissionDto = new UserPermissionDto();
                    userPermissionDto.setPermissionId(permissionDto.getId());
                    userPermissionDto.setUserId(dto.getUserId() != null ? dto.getUserId() : null);
                    userPermissionDto.setIsDeleted(true);
                    userPermissionDtoToDelete.add(userPermissionDto);
                });
                userPermissionService.update(userPermissionDtoToDelete);
            }
        }
    }

}
