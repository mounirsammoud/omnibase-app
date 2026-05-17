package fr.omnilog.omnibase_api.client.mapper;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.dto.ClientDto;
import fr.omnilog.omnibase_api.client.dto.ContactDto;
import fr.omnilog.omnibase_api.client.dto.TeamDto;
import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.entity.Contact;
import fr.omnilog.omnibase_api.client.entity.Team;
import fr.omnilog.omnibase_api.user.dto.UserDto;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ClientMapper {
    public static ClientDto clientToDto(Client client, List<String> commercial, Long nombreConsultant) {
        ClientDto clientDto = new ClientDto();
        clientDto.setId(client.getId());
        clientDto.setName(client.getName());
        if(DateUtils.isNotBlank(client.getLogo())){
            clientDto.setLogo(client.getLogo());
        }
        clientDto.setCommercial(commercial);
        if(nombreConsultant != null){
            clientDto.setNombreConsultants(nombreConsultant);
        }
        return clientDto;
    }

    public static ClientCreateDto clientToCreateDto(Client client, List<UserDto> commercials, List<Address> addresses, List<Contact> contacts, Long nombreConsultant) {
        ClientCreateDto clientCreateDto = new ClientCreateDto();
        clientCreateDto.setId(client.getId());
        clientCreateDto.setName(client.getName());
        clientCreateDto.setPhone(client.getPhone());
        clientCreateDto.setLogo(client.getLogo());
        if(!ObjectUtils.isEmpty(commercials)){
            clientCreateDto.setCommercials(commercials);
        }
        if(!ObjectUtils.isEmpty(addresses)){
            clientCreateDto.setAddress(addresses);
        }
        if(!ObjectUtils.isEmpty(contacts)){
            clientCreateDto.setContacts(contacts);
        }
        clientCreateDto.setNombreConsultants(nombreConsultant);
        return clientCreateDto;
    }
    public static List<ClientCreateDto> clientToDtos(List<Client> clients) {
        if (clients == null) {
            return new ArrayList<>();
        }
        List<ClientCreateDto> clientDtos = new ArrayList<>();
        for (Client client: clients){
            if (client != null) {
                clientDtos.add(clientToCreateDto(client, null, null, null, null));
            }
        }
        return clientDtos;
    }

    public static Client dtoCreationToClient(ClientCreateDto clientCreateDto) {
        Client client = new Client();
        client.setId(clientCreateDto.getId());
        client.setName(clientCreateDto.getName());
        client.setPhone(clientCreateDto.getPhone());
        if(DateUtils.isNotBlank(clientCreateDto.getLogo())){
            client.setLogo(clientCreateDto.getLogo());
        }
        if(clientCreateDto.getNombreConsultants() != null){
            client.setNombreConsultants(clientCreateDto.getNombreConsultants());
        }
        return client;
    }

    public static List<Client> dtoCreationToClients(List<ClientCreateDto> dtos) {
        if (dtos == null) {
            return null;
        }
        return dtos.stream().map(ClientMapper::dtoCreationToClient).collect(Collectors.toList());
    }

    public static Client dtoCreationToClient(ClientCreateDto clientCreateDto, Client existingClient) {
        Client client = !ObjectUtils.isEmpty(existingClient) ? existingClient : new Client();
        client.setId(clientCreateDto.getId());
        client.setName(clientCreateDto.getName());
        client.setPhone(clientCreateDto.getPhone());
        if(DateUtils.isNotBlank(clientCreateDto.getLogo())){
            client.setLogo(clientCreateDto.getLogo());
        }
        if(clientCreateDto.getNombreConsultants() != null){
            client.setNombreConsultants(clientCreateDto.getNombreConsultants());
        }
        return client;
    }

    public static ContactDto contactDto(Contact contact) {
        ContactDto contactDto = new ContactDto();
        contactDto.setId(contact.getId());
        contactDto.setFirstName(contact.getFirstName());
        contactDto.setLastName(contact.getLastName());
        contactDto.setPhone(contact.getPhone());
        return contactDto;
    }

    public static TeamDto teamDto(Team team) {
        TeamDto teamDto = new TeamDto();
        if (team != null) {
            teamDto.setId(team.getId());
            teamDto.setName(team.getName());
            teamDto.setOrigin(team.getOrigin());
        }
        return teamDto;
    }

}
