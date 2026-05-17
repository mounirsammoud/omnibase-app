package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.adresse.service.AdresseService;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.agence.repository.AgencyRepository;
import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.mapper.ClientMapper;
import fr.omnilog.omnibase_api.client.repository.ClientRepository;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.security.filter.SecurityConfig;
import fr.omnilog.omnibase_api.security.service.JwtService;
import fr.omnilog.omnibase_api.security.utilis.SecurityConstants;
import fr.omnilog.omnibase_api.user.dto.*;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.entity.UserClient;
import fr.omnilog.omnibase_api.user.entity.UserSkill;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.repository.UserClientRepository;
import fr.omnilog.omnibase_api.user.repository.UserPermissionRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.user.utils.permission.PermissionsManagment;
import fr.omnilog.omnibase_api.user.utils.userclient.UserClientManagment;
import fr.omnilog.omnibase_api.utils.Constant;
import fr.omnilog.omnibase_api.utils.DateUtils;
import fr.omnilog.omnibase_api.utils.FileUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final AdresseService adresseService;
    private final UserSkillService userSkillService;
    private final UserPermissionService userPermissionService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserPermissionRepository userPermissionRepository;
    private final PermissionService permissionService;
    private final SecurityConfig securityConfig;
    private final ClientRepository clientRepository;
    private final AgencyRepository agencyRepository;
    private final UserClientRepository userClientRepository;

    public List<UserDto> getUsers() {
        List<UserDto> userDtos = this.userRepository.findAllByDeletedFalseOrderByIdDesc().stream()
                .map(UserMapper::userToDto)
                .toList();
        userDtos.forEach(this::mapUserSKill);
        return userDtos;
    }

    public List<UserDto> getUsers(List<String> functionName) {
        try {
            List<UserDto> userDtos = this.userRepository.findByDeletedFalseAndFunctionCodeIn(functionName).stream()
                    .map(UserMapper::userToDto)
                    .toList();
            userDtos.forEach(this::mapUserSKill);
            userDtos.forEach(this::mapUserClient);
            return userDtos;
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    private void mapUserClient(UserDto userDto) {
        try {
            List<UserSkillDto> userSkillsDtos = userSkillService.findAllByUserId(userDto.getId())
                    .stream()
                    .map(UserMapper::userSkillToDto)
                    .filter(java.util.Objects::nonNull)
                    .collect(Collectors.toList());
            userDto.setUserSkills(userSkillsDtos);
        } catch (Exception e) {
            userDto.setUserSkills(new java.util.ArrayList<>());
        }
    }

    private void mapUserSKill(UserDto userDto) {
        try {
            List<Client> userClient = userClientRepository.findClients(userDto.getId());
            if (userClient != null) {
                List<ClientCreateDto> userClientDtos = ClientMapper.clientToDtos(userClient);
                userDto.setClients(userClientDtos);
            } else {
                userDto.setClients(new java.util.ArrayList<>());
            }
        } catch (Exception e) {
            userDto.setClients(new java.util.ArrayList<>());
        }
    }

    public UserCreateDto findById(Long id) {
        User user = this.userRepository.findById(id).orElse(null);
        if (user == null) {
            return null;
        }
        UserCreateDto userDto = UserMapper.userToDtoCreate(user);
        List<UserSkill> userSkills = userSkillService.findAllByUserId(id);
        if(!ObjectUtils.isEmpty(userSkills)){
            userDto.setUserSkills(userSkills);
        }
        List<Client> listClient = userClientRepository.findClients(id);
        if(!ObjectUtils.isEmpty(listClient)){
            userDto.setClients(ClientMapper.clientToDtos(listClient));
        }
        getFullInfos(userDto);
        return userDto;
    }

    public User findUserById(Long id) {
       return this.userRepository.findById(id).orElse(null);
    }



    private void saveUserSkill(List<UserSkill> userSkills, User userEdit) {
            for (UserSkill userSkill : userSkills) {
                userSkill.setUser(userEdit);
                userSkillService.createUserSkill(userSkill);
            }
    }

    public String getPath(FileDto fileDto, String subFolder) {
        String prefixPhoto = FileUtils.generateCode(4);
        if (DateUtils.isNotBlank(fileDto.getFileName()) && DateUtils.isNotBlank(fileDto.getExtension())) {

            String fileName = fileDto.getFileName() + "" + prefixPhoto + "." + fileDto.getExtension().toLowerCase();
            return FileUtils.getSubFolderPath(Constant.FOLDER_PROFILE_IMAGE, subFolder + "/" + fileName);
        }
        return "";
    }

    private void mapFile(FileDto file, User userSave, String typeFile) {
        if (!ObjectUtils.isEmpty(file)) {
            String fileName = FileUtils.saveFile(file, getPath(file, String.valueOf(userSave.getId())));
            if (typeFile.equals("avatar")) {
                userSave.setAvatar(fileName);
            }
            if (typeFile.equals("cv")) {
                userSave.setCv(fileName);
            }
            userRepository.save(userSave);
        }
    }

    @Transactional(rollbackFor = {NotFoundException.class, Exception.class})
    public User createUser(UserCreateDto userCreateDto) {

        User user = UserMapper.dtoCreationToUser(userCreateDto, null);
        if (user.getAddress() != null) {
            adresseService.createAddress(user.getAddress());
        }
        if (user.getAddress() != null) {
            user.setAddress(userCreateDto.getAddress());
        }
        User existingManager = this.userRepository.findById(userCreateDto.getManagerId()).orElse(null);
        if(!ObjectUtils.isEmpty(existingManager)){
            user.setManager(existingManager);
        }

        Agency existingAgency = this.agencyRepository.findById(userCreateDto.getAgencyId()).orElse(null);
        if(!ObjectUtils.isEmpty(existingAgency)){
            user.setAgency(existingAgency);
        }

        user.setCreatedAt(LocalDate.now());
        user.setPassword(userCreateDto.getPassword() != null ? securityConfig.passwordEncoder().encode(userCreateDto.getPassword()) :  securityConfig.passwordEncoder().encode(SecurityConstants.DEFAULT_PASSWORD));
        User userSave = userRepository.save(user);

        if(userCreateDto.getUserAvatar()!=null){
            mapFile(userCreateDto.getUserAvatar(), userSave, "avatar");
        }

        if (!ObjectUtils.isEmpty(userCreateDto.getUserCv())) {
            mapFile(userCreateDto.getUserCv(), userSave, "cv");

            String fileName = FileUtils.saveFile(userCreateDto.getUserCv(), String.valueOf(userSave.getId()));
            userSave.setCv(fileName);
        }

        if (!ObjectUtils.isEmpty(userCreateDto.getUserSkills())) {
            saveUserSkill(userCreateDto.getUserSkills(), userSave);
        }
        if(!ObjectUtils.isEmpty(userCreateDto.getClients())){
            // save userClient for each client
            for (ClientCreateDto clientDto : userCreateDto.getClients()) {
                Client existingClient = this.clientRepository.findById(clientDto.getId()).orElse(null);
                if(existingClient ==  null){
                    throw new NotFoundException(" id -> "+clientDto.getId()+" client non trouvé dans le  SI ");
                }
                UserClient userClient = new UserClient();
                userClient.setId(existingClient.getId() + "" + userSave.getId());
                userClient.setUser(userSave);
                userClient.setClient(existingClient);
                userClient.setCreatedAt(LocalDate.now());
                userClientRepository.save(userClient);
            }
        }

        final long userId = userSave.getId();
        userCreateDto.setUserId(userId);
        if(!ObjectUtils.isEmpty(userCreateDto.getPermissions())){
            // Récupération des permissions actuelles de l'utilisateur
            List<PermissionDto> newPermissionDto = userCreateDto.getPermissions();
            // Verify if id exist in userId
            List<Permission> currentPermission = this.userPermissionRepository.findPermissionByUserId(userCreateDto.getUserId());

            if(ObjectUtils.isEmpty(newPermissionDto) && !ObjectUtils.isEmpty(currentPermission)){
                userPermissionRepository.updatePermissionById(userCreateDto.getId());
            }else{
                PermissionsManagment.addOrdeletePermission(userCreateDto, newPermissionDto, currentPermission, userPermissionService);
            }
        }
        return userSave;
    }

    @Transactional(rollbackFor = { Exception.class})
    public UserCreateDto updateUser(UserCreateDto userCreateDto) {

        User existingUser = userRepository.findById(userCreateDto.getId()).orElse(null);
        if (existingUser == null) {
            return null;
        }

        User user = UserMapper.dtoCreationToUser(userCreateDto, existingUser);
        if(user.getAddress()!=null){
            adresseService.createAddress(user.getAddress());
        }

        if(!ObjectUtils.isEmpty(userCreateDto.getManagerId())){
            User existingManager = this.userRepository.findById(userCreateDto.getManagerId()).orElse(null);
            if(!ObjectUtils.isEmpty(existingManager)){
                user.setManager(existingManager);
            }
        }

        if(!ObjectUtils.isEmpty(userCreateDto.getAgencyId())){
            Agency existingAgency = this.agencyRepository.findById(userCreateDto.getAgencyId()).orElse(null);
            if(!ObjectUtils.isEmpty(existingAgency)){
                user.setAgency(existingAgency);
            }
        }

        user.setUpdatedAt(LocalDate.now());
        User userEdit = userRepository.save(user);

        // Delete all old userSkill before create new userSkill
        List<UserSkill> oldUserSkills = userSkillService.findAllByUserId(user.getId());
        if (!oldUserSkills.isEmpty()) {
            oldUserSkills.forEach(userSkillService::delete);
        }
        if (userCreateDto.getUserAvatar() != null) {
            mapFile(userCreateDto.getUserAvatar(), userEdit, "avatar");
        }
        if (userCreateDto.getUserCv() != null) {
            mapFile(userCreateDto.getUserCv(), userEdit, "cv");
        }

        // Create new userSkill
        if (!ObjectUtils.isEmpty(userCreateDto.getUserSkills())) {
            saveUserSkill(userCreateDto.getUserSkills(), userEdit);
        }
        userCreateDto.setUserId(userEdit.getId());
        // Récupération des permissions actuelles de l'utilisateur
        List<PermissionDto> newPermissionDto = userCreateDto.getPermissions();
        // Verify if id exist in userId
        List<Permission> currentPermission = this.userPermissionRepository.findPermissionByUserId(userCreateDto.getUserId());
        // Ajout des nouvelles permissions
    //    addOrdeletePermission(userCreateDto, newPermissionDto, currentPermission);
        if(ObjectUtils.isEmpty(newPermissionDto) && !ObjectUtils.isEmpty(currentPermission)){
            userPermissionRepository.updatePermissionById(userCreateDto.getId());
        }else{
            PermissionsManagment.addOrdeletePermission(userCreateDto, newPermissionDto, currentPermission, userPermissionService);
        }

        // Récupération des clients de l'utilisateur
        List<ClientCreateDto> newClientsDto = userCreateDto.getClients();
        List<Client> currentClient = userClientRepository.findClients(userEdit.getId());
        UserClientManagment.removeOrAddClient(user, newClientsDto, currentClient,userClientRepository );

        UserCreateDto userEditDto = UserMapper.userToDtoCreate(userEdit);
        getFullInfos(userEditDto);
        return userEditDto;
    }

    public User deleteUser(Long idUser) {
        User user = userRepository.findById(idUser).orElse(null);
        if (user == null) {
            return null;
        }
        user.setDeleted(true);
        user.setDeletedAt(LocalDate.now());
        return this.userRepository.save(user);
    }

    public UserDto authenticate(UserDto userDto){
        UserDto response = new UserDto();
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userDto.getEmail(), userDto.getPassword())
        );
        var user = userRepository.findFirstByEmailIgnoreCaseAndDeletedFalseOrderByIdAsc(userDto.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException(" User non trouvé. "));
        //get roles
        String roles = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.joining(","));

        Map<String,Object> map = new HashMap<>();
        map.put("scope",roles);
        map.put("name", user.getFirstName() + " " + user.getLastName());
        if(!ObjectUtils.isEmpty(user.getAvatar())){
            map.put("profilePath", user.getAvatar() );
        }
        map.put("userId", user.getId());
        var jwtToken = jwtService.generateToken(map,userDto.getEmail());
        response.setAccessToken(jwtToken);
        return response;
    };


    public List<UserDto> getUsersWhereFunctionNotIn(List<String> functionName) {
        List<UserDto> userDtos = userRepository.findByDeletedFalseAndFunctionNameNotIn(functionName).stream()
                .map(UserMapper::userToDto)
                .collect(Collectors.toList());
        userDtos.forEach(this::mapUserSKill);
        userDtos.forEach(this::mapUserClient);
        return userDtos;
    }

    public UserDto findProfilePictureById(String userName) {
        User user = this.userRepository.findFirstByEmailIgnoreCaseAndDeletedFalseOrderByIdAsc(userName).orElse(null);
        return user != null ? UserMapper.UserAvatarDto(user) : null;
    }

    private void getFullInfos(UserCreateDto dto){
        if(!ObjectUtils.isEmpty(dto.getId())){
            List<PermissionDto> permissions = permissionService.findListPermissionsByUserId(dto.getId());
            if(!ObjectUtils.isEmpty(permissions)){
                dto.setPermissions(permissions);
            }
        }
    }
}
