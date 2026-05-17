package fr.omnilog.omnibase_api.user.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.agence.entity.Agency;
import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.entity.Client;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class UserDto {
    private Long id;
    private String fullName;
    private String avatar;

    // private Manager manager; Todo à mettre en place une fois que cette classes sera crée
    // private List<Client> clients; Todo à mettre en place une fois que cette classes sera crée
    private String email;
 //   private String address;
    private Address address;
    private String portable;
    private List<UserSkillDto> userSkills;
    private String password;
    private String accessToken;
    private String firstName;
    private String lastName;
    private FunctionDto functions;
    private Long managerId;
    private UserDto manager;
    private Long clientId;
    private Client client;
    private Long agencyId;
    private Agency agency;
    private List<PermissionDto> newPerm;
    private List<PermissionDto> permissions;
  //  private List<ClientDto> clients;
    private List<ClientCreateDto> clients;

}
