package fr.omnilog.omnibase_api.user.mapper;

import fr.omnilog.omnibase_api.user.dto.*;
import fr.omnilog.omnibase_api.user.entity.*;
import fr.omnilog.omnibase_api.utils.EGender;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public static UserDto userToDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setFullName(user.getFirstName() + " " + user.getLastName());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        if(user.getAvatar()!= null){
            userDto.setAvatar(user.getAvatar());
        }
        userDto.setEmail(user.getEmail());
        if(user.getAddress()!= null){
            userDto.setAddress(!ObjectUtils.isEmpty(user.getAddress()) ? user.getAddress() : null);
        }

        if(user.getManager()!= null){
            userDto.setManager(managerToDto(user.getManager()));
        }

        if(user.getPortable()!= null){
            userDto.setPortable(user.getPortable());
        }

        if(user.getFunction()!= null){
            userDto.setFunctions(functionToDto(user.getFunction()));
        }

        if(user.getAgency()!= null){
            userDto.setAgency(user.getAgency());
        }

        return userDto;
    }

    public static UserDto managerToDto(User user) {
        UserDto userDto = new UserDto();
        if (user != null) {
            userDto.setId(user.getId());
            userDto.setFullName((user.getFirstName() != null ? user.getFirstName() : "") + " " + (user.getLastName() != null ? user.getLastName() : ""));
            userDto.setFirstName(user.getFirstName());
            userDto.setLastName(user.getLastName());
            userDto.setEmail(user.getEmail());
        }
        return userDto;
    }


    public static UserCreateDto userToDtoCreate(User user) {
        if (user == null) {
            return null;
        }
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setId(user.getId());

        userCreateDto.setFirstName(user.getFirstName());
        userCreateDto.setLastName(user.getLastName());
        if(user.getBirthday()!= null){
            userCreateDto.setBirthday(user.getBirthday());
        }
        if(user.getStartDate()!= null){
            userCreateDto.setStartDate(user.getStartDate());
        }
        if(user.getEndDate()!= null){
            userCreateDto.setEndDate(user.getEndDate());
        }
        if(user.getGender()!= null){
            userCreateDto.setGender(user.getGender().name());
        }
        if(user.getAvatar()!= null){
            userCreateDto.setAvatar(user.getAvatar());
        }
        if(user.getCv()!= null){
            userCreateDto.setCv(user.getCv());
        }
        userCreateDto.setEmail(user.getEmail());
        if(user.getPortable()!= null){
            userCreateDto.setPortable(user.getPortable());
        }
        if(user.getRole()!= null){
            userCreateDto.setRole(user.getRole());
        }
        if(user.getFunction()!= null){
            userCreateDto.setFunction(user.getFunction());
        }
        if(user.getAddress()!= null){
            userCreateDto.setAddress(user.getAddress());
        }
        if(user.getManager()!= null){
            userCreateDto.setManager(user.getManager());
        }
        /*
        if(user.getClient()!= null){
            userCreateDto.setClient(user.getClient());
        }
        */

        if(user.getAgency()!= null){
            userCreateDto.setAgency(user.getAgency());
        }

        return userCreateDto;
    }



    public static User dtoCreationToUser(UserCreateDto userCreateDto, User existingUser) {
        User user = !ObjectUtils.isEmpty(existingUser) ? existingUser : new User();
        return getUser(userCreateDto, user);
    }

    private static User getUser(UserCreateDto userCreateDto, User user) {
        if(userCreateDto.getId()!= null){
            user.setId(userCreateDto.getId());
        }
        user.setFirstName(userCreateDto.getFirstName());
        user.setLastName(userCreateDto.getLastName());
        if(userCreateDto.getBirthday()!= null){
            user.setBirthday(userCreateDto.getBirthday());
        }

        if(userCreateDto.getStartDate()!= null){
            user.setStartDate(userCreateDto.getStartDate());
        }
        if(userCreateDto.getEndDate()!= null){
            user.setEndDate(userCreateDto.getEndDate());
        }

        if(userCreateDto.getGender()!= null){
            user.setGender(EGender.valueOf(userCreateDto.getGender()));
        }
        if(userCreateDto.getAvatar()!= null){
            user.setAvatar(userCreateDto.getAvatar());
        }
        if(userCreateDto.getCv()!= null){
            user.setCv(userCreateDto.getCv());
        }

        user.setEmail(userCreateDto.getEmail());

        if(userCreateDto.getPortable()!= null){
            user.setPortable(userCreateDto.getPortable());
        }
        if(userCreateDto.getRole()!= null){
            user.setRole(userCreateDto.getRole());
        }

        if(userCreateDto.getFunction()!= null){
            user.setFunction(userCreateDto.getFunction());
        }

        if(userCreateDto.getAddress()!= null){
            user.setAddress(userCreateDto.getAddress());
        }

        if(userCreateDto.getManager()!= null){
            user.setManager(userCreateDto.getManager());
        }

        /*
        if(userCreateDto.getClient()!= null){
            user.setClient(userCreateDto.getClient());
        }
        */
        if(userCreateDto.getAgency()!= null){
            user.setAgency(userCreateDto.getAgency());
        }

        if(!ObjectUtils.isEmpty(userCreateDto.getPassword())){
            user.setPassword(userCreateDto.getPassword());
        }
        return user;
    }

    public static RoleDto roleToDto(Role role) {
        RoleDto roleDto = new RoleDto();
        roleDto.setId(role.getId());
        roleDto.setName(role.getName());
        roleDto.setNameResume(role.getNameResume());
        return roleDto;
    }

    public static Role dtoToRole(RoleDto roleDto) {
        Role role = new Role();
        role.setId(roleDto.getId());
        role.setName(roleDto.getName());
        role.setNameResume(roleDto.getNameResume());
        return role;
    }

    public static FunctionDto functionToDto(Function function) {
        FunctionDto functionDto = new FunctionDto();
        if(function != null){
            try {
                if (function.getId() != null) {
                    functionDto.setId(function.getId());
                }
                functionDto.setName(function.getName() != null ? function.getName() : "Unknown");
                functionDto.setNameResume(function.getNameResume() != null ? function.getNameResume() : "Unknown");
                functionDto.setCode(function.getCode() != null ? function.getCode() : "UNKNOWN");
            } catch (Exception e) {
                functionDto.setName("Error Loading");
                functionDto.setCode("ERROR");
            }
        }
        return functionDto;
    }

    public static Function dtoToFunction(FunctionDto functionDto) {
        Function function = new Function();
        if(functionDto != null){
            if(functionDto.getId()!=null){
                function.setId(functionDto.getId());
            }
            function.setName(functionDto.getName());
            function.setNameResume(functionDto.getNameResume());
            function.setCode(functionDto.getCode());
        }
        return function;
    }

    public static UserSkillDto userSkillToDto(UserSkill userSkill) {
        UserSkillDto userSkillDto = new UserSkillDto();
        if (userSkill != null && userSkill.getSkill() != null) {
            userSkillDto.setName(userSkill.getSkill().getName());
            userSkillDto.setColor(userSkill.getSkill().getColor());
        } else {
            userSkillDto.setName("Unknown Skill");
            userSkillDto.setColor("#CCCCCC");
        }
        if (userSkill != null) {
            userSkillDto.setRating(userSkill.getRating());
        }
        return userSkillDto;
    }

    public static List<UserSkillDto> userSkillToDtos(List<UserSkill> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream().map(UserMapper::userSkillToDto).collect(Collectors.toList());
    }

    public static Skill dtoToSkill(SkillDto skillDto) {
        Skill skill = new Skill();
        skill.setId(skillDto.getId());
        skill.setName(skillDto.getName());
        skill.setColor(skillDto.getColor());
        return skill;
    }

    public static SkillDto skillToDto(Skill skill) {
        SkillDto skillDto = new SkillDto();
        skillDto.setName(skill.getName());
        skillDto.setColor(skill.getColor());
        skillDto.setId(skill.getId());
        return skillDto;
    }

    public static List<SkillDto> skillToDtos(List<Skill> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream().map(UserMapper::skillToDto).collect(Collectors.toList());
    }


    public static Permission dtoToPermission(PermissionDto permissionDto) {
        Permission permission = new Permission();
        permission.setId(permissionDto.getId());
        permission.setName(permissionDto.getName());
        if(!ObjectUtils.isEmpty(permissionDto.getPermission())){
            permission.setPermission(permissionDto.getPermission());
        }
        return permission;
    }

    public static PermissionDto permissionToDto(Permission permission) {
        PermissionDto permissionDto = new PermissionDto();
        permissionDto.setId(permission.getId());
        permissionDto.setName(permission.getName());
        if(!ObjectUtils.isEmpty(permissionDto.getPermission())){
            permissionDto.setPermission(permission.getPermission());
        }
        return permissionDto;
    }

    public static List<PermissionDto> permissionToDtos(List<Permission> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream().map(UserMapper::permissionToDto).collect(Collectors.toList());
    }

    public static User dtoCreationToUser(UserCreateDto userCreateDto) {
        User user = new User();
        user.setId(userCreateDto.getId());
        return getUser(userCreateDto, user);
    }


    public static List<User> dtoCreationToUsers(List<UserCreateDto> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream().map(UserMapper::dtoCreationToUser).collect(Collectors.toList());
    }

    public static List<UserDto> userToDtos(List<User> users) {
        if (users == null) {
            return null;
        }
        return users.stream().map(UserMapper::userToDto).collect(Collectors.toList());
    }

    public static UserDto UserAvatarDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        if(user.getAvatar()!= null){
            userDto.setAvatar(user.getAvatar());
        }
        return userDto;
    }

}
