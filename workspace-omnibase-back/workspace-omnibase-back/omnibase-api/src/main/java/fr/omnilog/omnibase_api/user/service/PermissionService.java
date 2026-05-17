package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.PermissionDto;
import fr.omnilog.omnibase_api.user.dto.UserPermissionDto;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.UserPermission;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.mapper.UserPermissionMapper;
import fr.omnilog.omnibase_api.user.repository.PermissionRepository;
import fr.omnilog.omnibase_api.user.repository.UserPermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PermissionService {
    private final PermissionRepository permissionRepository;
    private final UserPermissionRepository userPermissionRepository;
    private final UserPermissionMapper userPermissionMapper;

    public List<PermissionDto> findAll() {
        return this.permissionRepository.findAll().stream()
                .map(UserMapper::permissionToDto)
                .collect(Collectors.toList());
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public PermissionDto create(PermissionDto permissionDto) {
        if (permissionDto.getName() == null) {
            throw new NotFoundException("  Prière renseigner obligatoirement l'attribut nom");
        }
        // Verify if id exist in eventType
        Permission existingSkillName = this.permissionRepository.findByName(permissionDto.getName());
        if(existingSkillName != null){
            throw new ExistingDataException(" cette permission -> "+permissionDto.getName()+" existe déjà dans le  SI ");
        }

        Permission permission = UserMapper.dtoToPermission(permissionDto);
        Permission permissionSaved = this.permissionRepository.save(permission);
        return UserMapper.permissionToDto(permissionSaved);
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public PermissionDto update(PermissionDto permissionDto) throws Exception {
        if (permissionDto.getId() == null) {
            throw new Exception(" Prière renseigner obligatoirement l'attribut id ");
        }

        // Verify if id exist in bd
        Optional<Permission> existingPermission = this.permissionRepository.findById(permissionDto.getId());
        if(existingPermission.isEmpty()){
            throw new NotFoundException(" id -> "+permissionDto.getId()+" non trouvé dans le  SI ");
        }

        Permission _existingPermission = existingPermission.get();

        Permission existingSkillName = this.permissionRepository.findByName(permissionDto.getName());
        if(existingSkillName != null && !existingPermission.get().getName().equalsIgnoreCase(permissionDto.getName())){
            throw new ExistingDataException(" cette technologie -> "+permissionDto.getName()+" existe déjà dans le  SI ");
        }
        if(!permissionDto.getName().isEmpty()){
            _existingPermission.setName( permissionDto.getName() );
        }
        Permission permisssionSaved = this.permissionRepository.save(_existingPermission);
        return UserMapper.permissionToDto(permisssionSaved);
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class})
    public void  deleteById(Long id) {
        if (id == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
        }
        // Verify if id exist in Skill
        Optional<Permission> existingPermission = permissionRepository.findById(id);
        if(existingPermission.isEmpty()){
            throw new NotFoundException(" id -> "+id+" non trouvé dans le  SI ");
        }
        // Maj in BD
        permissionRepository.delete(existingPermission.get());
    }

    /*
    public List<PermissionDto> findUserPermissionsByUserId(Long userId) {
        if (userId == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut userId ");
        }
        // Verify if id exist in userId
        List<Permission> existingPermissions = this.userPermissionRepository.findPermissionByUserId(userId);
        if (existingPermissions == null) {
            throw new NotFoundException(" userId -> " + userId + " non trouvé dans le  SI ");
        }
        return UserMapper.permissionToDtos(existingPermissions);
    }
    */

    public List<PermissionDto> findListPermissionsByUserId(Long userId) {
        if (userId == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut userId ");
        }
        // Verify if id exist in userId
        List<Permission> existingPermission = this.userPermissionRepository.findPermissionByUserId(userId);
        if (existingPermission == null) {
            throw new NotFoundException(" userId -> " + userId + " non trouvé dans le  SI ");
        }
        return UserMapper.permissionToDtos(existingPermission);
    }


    public List<PermissionDto> findPermissionsWhoseUserHasNot(Long userId) {
        if (userId == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut userId ");
        }
        // Verify if id exist in userId
        List<Permission> existingPermission = this.permissionRepository.findPermissionsWhoseUserHasNot(userId);
        if (existingPermission == null) {
            throw new NotFoundException(" userId -> " + userId + " non trouvé dans le  SI ");
        }
        return UserMapper.permissionToDtos(existingPermission);
    }

    public List<PermissionDto> findListPermissionsByUserId(List<PermissionDto> listPerm) {
        List<Long> listPermissionId = listPerm.stream().map(PermissionDto::getId).toList();
        // Verify if id exist in userId
        List<Permission> existingPermission = this.permissionRepository.findNotUsedPermissions(listPermissionId);
        return UserMapper.permissionToDtos(existingPermission);
    }




}
