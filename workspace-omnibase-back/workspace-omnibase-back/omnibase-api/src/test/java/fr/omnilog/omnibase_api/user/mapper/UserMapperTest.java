package fr.omnilog.omnibase_api.user.mapper;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.user.dto.*;
import fr.omnilog.omnibase_api.user.entity.*;
import fr.omnilog.omnibase_api.utils.EGender;
import org.apache.catalina.Manager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class UserMapperTest {
    User user;
    Function function;
    Address address;
    Role role;
    Skill skill;
    UserSkill userSkill;
    Agency agency;

    @BeforeEach
    void setUp() {
        user = new User();

        function = new Function();
        function.setId(1L);
        function.setName("Consultant");
        function.setNameResume("Consultant");

        role = new Role();
        role.setId(1L);
        role.setName("User");
        role.setNameResume("User");

        user.setId(1L);
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setBirthday(LocalDate.of(1995, 2, 22));
        user.setAvatar("avatar.jpg");
        user.setCv("cv.pdf");
        user.setGender(EGender.MALE);

        user.setFunction(function);
        user.setEmail("john.doe@example.com");
        address = new Address();
        address.setId(1L);
        address.setCity("Lyon");
        address.setStreet("34 Grande Rue de la Guillotière");
        address.setZipCode("69007");
        user.setAddress(address);
        user.setPortable("987654321");
        user.setDeleted(false);
        user.setRole(role);

        skill = new Skill();
        skill.setId(1L);
        skill.setName("Java");
        skill.setColor("#F2ddAC");

        userSkill = new UserSkill();
        userSkill.setUser(user);
        userSkill.setSkill(skill);
        userSkill.setRating(4);
        agency = new Agency();;
        agency.setName("Paris");
        agency.setPortable("987654322");
        agency.setAddress("Place du marché les sablons");

    }

    @Test
    void userToDto() {
        UserDto userDto = UserMapper.userToDto(user);
        Assertions.assertEquals(user.getId(), userDto.getId());
        Assertions.assertEquals(user.getFirstName() + " " + user.getLastName(), userDto.getFullName());
        Assertions.assertEquals(user.getAvatar(), userDto.getAvatar());
        Assertions.assertEquals(user.getEmail(), userDto.getEmail());
        Assertions.assertEquals(user.getAddress(), userDto.getAddress());
        Assertions.assertEquals(user.getPortable(), userDto.getPortable());
    }

    @Test
    void userToDtoCreate() {
        UserCreateDto userCreateDto = UserMapper.userToDtoCreate(user);
        Assertions.assertEquals(user.getId(), userCreateDto.getId());
        Assertions.assertEquals(user.getFirstName(), userCreateDto.getFirstName());
        Assertions.assertEquals(user.getLastName(), userCreateDto.getLastName());
        Assertions.assertEquals(user.getBirthday(), userCreateDto.getBirthday());
        Assertions.assertEquals(user.getGender().name(), userCreateDto.getGender());
        Assertions.assertEquals(user.getAvatar(), userCreateDto.getAvatar());
        Assertions.assertEquals(user.getCv(), userCreateDto.getCv());
        Assertions.assertEquals(user.getEmail(), userCreateDto.getEmail());
        Assertions.assertEquals(user.getPortable(), userCreateDto.getPortable());
        Assertions.assertEquals(user.getRole(), userCreateDto.getRole());
        Assertions.assertEquals(user.getFunction(), userCreateDto.getFunction());
        Assertions.assertEquals(user.getAddress(), userCreateDto.getAddress());
        Assertions.assertEquals(user.getManager(), userCreateDto.getManager());
        Assertions.assertEquals(user.getAgency(), userCreateDto.getAgency());
    }

    @Test
    void dtoCreationToUser() {
        UserCreateDto userCreateDto = UserMapper.userToDtoCreate(user);
        User userFromCreateDto = UserMapper.dtoCreationToUser(userCreateDto, null);
        Assertions.assertEquals(userCreateDto.getId(), userFromCreateDto.getId());
        Assertions.assertEquals(userCreateDto.getFirstName(), userFromCreateDto.getFirstName());
        Assertions.assertEquals(userCreateDto.getLastName(), userFromCreateDto.getLastName());
        Assertions.assertEquals(userCreateDto.getBirthday(), userFromCreateDto.getBirthday());
        Assertions.assertEquals(EGender.valueOf(userCreateDto.getGender()), userFromCreateDto.getGender());
        Assertions.assertEquals(userCreateDto.getAvatar(), userFromCreateDto.getAvatar());
        Assertions.assertEquals(userCreateDto.getCv(), userFromCreateDto.getCv());
        Assertions.assertEquals(userCreateDto.getEmail(), userFromCreateDto.getEmail());
        Assertions.assertEquals(userCreateDto.getPortable(), userFromCreateDto.getPortable());
        Assertions.assertEquals(userCreateDto.getRole(), userFromCreateDto.getRole());
        Assertions.assertEquals(userCreateDto.getFunction(), userFromCreateDto.getFunction());
        Assertions.assertEquals(userCreateDto.getAddress(), userFromCreateDto.getAddress());
        Assertions.assertEquals(userCreateDto.getManager(), userFromCreateDto.getManager());
        Assertions.assertEquals(userCreateDto.getAgency(), userFromCreateDto.getAgency());


    }

    @Test
    void roleToDto() {
        RoleDto roleDto = UserMapper.roleToDto(role);
        Assertions.assertEquals(role.getId(), roleDto.getId());
        Assertions.assertEquals(role.getName(), roleDto.getName());
        Assertions.assertEquals(role.getNameResume(), roleDto.getNameResume());
    }

    @Test
    void dtoToRole() {
        RoleDto roleDto = UserMapper.roleToDto(role);
        Role roleFromDto = UserMapper.dtoToRole(roleDto);
        Assertions.assertEquals(roleDto.getId(), roleFromDto.getId());
        Assertions.assertEquals(roleDto.getName(), roleFromDto.getName());
        Assertions.assertEquals(roleDto.getNameResume(), roleFromDto.getNameResume());
    }

    @Test
    void functionToDto() {
        FunctionDto functionDto = UserMapper.functionToDto(function);
        Assertions.assertEquals(function.getId(), functionDto.getId());
        Assertions.assertEquals(function.getName(), functionDto.getName());
        Assertions.assertEquals(function.getNameResume(), functionDto.getNameResume());
    }

    @Test
    void dtoToFunction() {
        FunctionDto functionDto = UserMapper.functionToDto(function);
        Function functionFromDto = UserMapper.dtoToFunction(functionDto);
        Assertions.assertEquals(functionDto.getId(), functionFromDto.getId());
        Assertions.assertEquals(functionDto.getName(), functionFromDto.getName());
        Assertions.assertEquals(functionDto.getNameResume(), functionDto.getNameResume());
    }

    @Test
    void userSkillToDto() {
        UserSkillDto userSkillDto = UserMapper.userSkillToDto(userSkill);
        Assertions.assertEquals(userSkillDto.getName(), userSkill.getSkill().getName());
        Assertions.assertEquals(userSkillDto.getColor(), userSkill.getSkill().getColor());
        Assertions.assertEquals(userSkillDto.getRating(), userSkill.getRating());
    }

    @Test
    void dtoToSkill() {
        SkillDto skillDto = UserMapper.skillToDto(skill);
        Skill skillFromDto = UserMapper.dtoToSkill(skillDto);
        Assertions.assertEquals(skillDto.getId(), skillFromDto.getId());
        Assertions.assertEquals(skillDto.getName(), skillFromDto.getName());
        Assertions.assertEquals(skillDto.getColor(), skillFromDto.getColor());
    }

    @Test
    void skillToDto() {
        SkillDto skillDto = UserMapper.skillToDto(skill);
        Assertions.assertEquals(skill.getId(), skillDto.getId());
        Assertions.assertEquals(skill.getName(), skillDto.getName());
        Assertions.assertEquals(skill.getColor(), skillDto.getColor());
    }
}