package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.UserPermissionDto;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.entity.UserPermission;
import fr.omnilog.omnibase_api.user.mapper.UserPermissionMapper;
import fr.omnilog.omnibase_api.user.repository.PermissionRepository;
import fr.omnilog.omnibase_api.user.repository.UserPermissionRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserPermissionService {
    private final UserPermissionRepository userPermissionRepository;
    private final UserPermissionMapper userPermissionMapper;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;


    @Transactional(rollbackFor = { NotFoundException.class, Exception.class, ExistingDataException.class})
    public List<UserPermissionDto> create(List<UserPermissionDto> userPermissionDtos) {
        List<UserPermission> items = new ArrayList<>();
        for (UserPermissionDto dto : userPermissionDtos) {
            // Verify if userId exist in bd
            if (dto.getUserId() == null) {
                throw new NotFoundException("  Prière renseigner obligatoirement l'attribut userId");
            }
            User extingUser = userRepository.findByIdAndDeletedFalse(dto.getUserId())
                    .orElseThrow(() -> new NotFoundException(" User non trouvé. "));
            // Verify if permissionId exist in bd
            if (dto.getPermissionId() == null) {
                throw new NotFoundException("  Prière renseigner obligatoirement l'attribut permissionId");
            }
            Permission existingPermission = this.permissionRepository.findById(dto.getPermissionId())
                    .orElseThrow(() -> new NotFoundException(" permissionId non trouvé. "));

            UserPermission entityToSave = userPermissionMapper.toEntity(dto, existingPermission, extingUser);
            entityToSave.setCreatedBy(dto.getUserId() != null ? dto.getUserId().intValue() : null);
            entityToSave.setIsDeleted(false);
            items.add(entityToSave);
        }
        List<UserPermission> itemsSaved = null;
        if (!items.isEmpty()) {
            // inserer les donnees en base de donnees
            itemsSaved = userPermissionRepository.saveAll((Iterable<UserPermission>) items);
        }
        return userPermissionMapper.toDtos(itemsSaved);
    }



    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public List<UserPermissionDto> update(List<UserPermissionDto> userPermissionDtos) {

        List<UserPermission> items = new ArrayList<>();

        for (UserPermissionDto dto : userPermissionDtos) {
            // Verify if userId exist in bd
            if (dto.getUserId() == null) {
                throw new NotFoundException("  Prière renseigner obligatoirement l'attribut userId");
            }

             userRepository.findByIdAndDeletedFalse(dto.getUserId())
                    .orElseThrow(() -> new NotFoundException(" UserId -> "+dto.getUserId()+" non trouvé. "));


            // Verify if permissionId exist in bd
            if (dto.getPermissionId() == null) {
                throw new NotFoundException("  Prière renseigner obligatoirement l'attribut permissionId");
            }

             this.permissionRepository.findById(dto.getPermissionId())
                    .orElseThrow(() -> new NotFoundException(" permissionId -> "+dto.getPermissionId()+" non trouvé. "));

            // Récupération des
            UserPermission existingUserPermission = userPermissionRepository.findByUserIdAndPermissionIdAndIsDeletedFalse(dto.getUserId(), dto.getPermissionId());

            if(dto.getIsDeleted() != null){
                existingUserPermission.setIsDeleted(dto.getIsDeleted());
            }
            existingUserPermission.setUpdatedAt(LocalDate.now());
            existingUserPermission.setCreatedBy(dto.getUserId() != null ? dto.getUserId().intValue() : null);
            items.add(existingUserPermission);
        }
        List<UserPermission> itemsSaved = null;
        if (!items.isEmpty()) {
            // inserer les donnees en base de donnees
            itemsSaved = userPermissionRepository.saveAll((Iterable<UserPermission>) items);
        }
        return userPermissionMapper.toDtos(itemsSaved);
    }

}
