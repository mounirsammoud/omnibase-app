package fr.omnilog.omnibase_api.client.dto;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.client.entity.Contact;
import fr.omnilog.omnibase_api.user.dto.FileDto;
import fr.omnilog.omnibase_api.user.dto.UserDto;
import lombok.Data;

import java.util.List;

@Data
public class ClientCreateDto {
    private Long id;
    private String name;
    private String phone;
    private String logo;
    private Long nombreConsultants;
    private List<UserDto> commercials;
    private List<Address> address;
    private List<Contact> contacts;
    private FileDto file;
    private List<UserDto> consultants;
}
