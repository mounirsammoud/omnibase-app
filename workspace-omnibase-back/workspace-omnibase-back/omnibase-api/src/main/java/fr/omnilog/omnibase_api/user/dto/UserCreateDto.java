package fr.omnilog.omnibase_api.user.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.agence.dto.AgencyCreateDto;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.user.entity.Function;
import fr.omnilog.omnibase_api.user.entity.Role;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.entity.UserSkill;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

@Data
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserCreateDto {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthday;
    private String avatar;
    private String cv;
    private String email;
    private String portable;
    private Role role;
    private Function function;
    private Address address;
    private String gender;
    private List<UserSkill> userSkills;
    private FileDto userAvatar;
    private FileDto userCv;
    private String password;
    private List<PermissionDto> permissions;
    private Long userId;
    private AgencyCreateDto agencyCreateDto;
    private Long managerId;
    private User manager;
    private Long clientId;
    private Client client;
    private List<ClientCreateDto> clients;
    private Long agencyId;
    private Agency agency;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<PermissionDto> newPerm;

}
