package fr.omnilog.omnibase_api.user.utils.userclient;

import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.mapper.ClientMapper;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.entity.UserClient;
import fr.omnilog.omnibase_api.user.repository.UserClientRepository;
import org.springframework.util.ObjectUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class UserClientManagment {
    private UserClientManagment(){}

    public static void removeOrAddClient(User user, List<ClientCreateDto> newClient, List<Client> currentClient,
                                UserClientRepository userClientRepository) {

        // Suppression de la liste des clients du user
        if(ObjectUtils.isEmpty(newClient)){
            if(!ObjectUtils.isEmpty(currentClient))
            userClientRepository.deleteUserClientByUserId(user.getId());
        }else {

            List<Client> clientToDelete = currentClient
                    .stream()
                    .filter(curCli-> newClient
                            .stream()
                            .noneMatch(newCli-> newCli.getId()!= null && curCli.getId() != null && newCli.getId().equals(curCli.getId())))
                    .toList();

            List<ClientCreateDto> clientDto = newClient
                    .stream()
                    .filter(newCli -> currentClient
                            .stream()
                            .noneMatch(currentCli -> newCli.getId()!= null && currentCli.getId() != null && newCli.getId().equals(currentCli.getId())))
                    .toList();

            List<Client> clientToCreateToEntity = ClientMapper.dtoCreationToClients(clientDto);
            if(!ObjectUtils.isEmpty(clientToCreateToEntity)){
                List<UserClient> clientUsers = new ArrayList<>();
                clientToCreateToEntity.forEach(client -> {
                    UserClient userClient = new UserClient();
                    userClient.setId(user.getId() + "" + client.getId());
                    userClient.setUser(user);
                    userClient.setClient(client);
                    userClient.setCreatedAt(LocalDate.now());
                    clientUsers.add(userClient);
                });
                userClientRepository.saveAll(clientUsers);
            }
            if(!ObjectUtils.isEmpty(clientToDelete)){
                userClientRepository.deleteUserClientByListClient(user.getId(), clientToDelete);
            }
        }

    }
}
