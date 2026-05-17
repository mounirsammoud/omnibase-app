package fr.omnilog.omnibase_api.client.service;

import fr.omnilog.omnibase_api.adresse.entity.Address;
import fr.omnilog.omnibase_api.adresse.repository.AddressRepository;
import fr.omnilog.omnibase_api.adresse.service.AdresseService;
import fr.omnilog.omnibase_api.client.dto.ClientCreateDto;
import fr.omnilog.omnibase_api.client.dto.ClientDto;
import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.entity.ClientContact;
import fr.omnilog.omnibase_api.client.entity.ClientUser;
import fr.omnilog.omnibase_api.client.entity.Contact;
import fr.omnilog.omnibase_api.client.mapper.ClientMapper;
import fr.omnilog.omnibase_api.client.repository.ClientContactRepository;
import fr.omnilog.omnibase_api.client.repository.ClientRepository;
import fr.omnilog.omnibase_api.client.repository.ClientUserRepository;
import fr.omnilog.omnibase_api.client.repository.ContactRepository;
import fr.omnilog.omnibase_api.user.dto.*;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.repository.UserClientRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.user.service.UserService;
import fr.omnilog.omnibase_api.utils.Constant;
import fr.omnilog.omnibase_api.utils.EFunction;
import fr.omnilog.omnibase_api.utils.FileUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;
    private final UserService userService;
    private final ClientContactRepository clientContactRepository;
    private final ClientUserRepository clientUserRepository;
    private final AdresseService addressService;
    private final AddressRepository addressRepository;
    private final ContactRepository contactRepository;
    private final UserClientRepository userClientRepository;
    private final UserRepository userRepository;
    final List<String> functionConsultantsCodes = Arrays.asList(EFunction.CONSULTANT.getCode(), EFunction.CTO.getCode());

    public List<ClientDto> getClients() {
        List<ClientDto> clientDtoList = new ArrayList<ClientDto>();
        List<Client> clients = this.clientRepository.findAllByDeletedFalseOrderByIdDesc();
        for (Client client : clients) {
            List<String> commercials = new ArrayList<>();
            for (UserDto userDto : getCommercials(client.getId())) {
                String fullName = userDto.getFullName();
                commercials.add(fullName);
            }
            Long numberOfConsultant = getNumberOfConsultantByClientId(client.getId());
            clientDtoList.add(ClientMapper.clientToDto(client, commercials,numberOfConsultant));
        }
        return clientDtoList;
    }

    public Integer numberOfClient(Long id){
        Integer number = clientUserRepository.numberOfConsultant(id, EFunction.COMMERCIAL.getCode());
        return number != null ? number:0;
    }

    public ClientCreateDto findById(Long id) {
        List<UserDto> commercials = getCommercials(id);
        List<Address> addresses = addressService.findAllByClientId(id);
        List<Contact> contacts = clientContactRepository.findContactByClientId(id);
        Long numberOfConsultant = getNumberOfConsultantByClientId(id);
        ClientCreateDto clientCreateDto = ClientMapper.clientToCreateDto(Objects.requireNonNull(this.clientRepository.findById(id).orElse(null)), commercials, addresses,contacts,numberOfConsultant);
        List<UserDto> consultants = getConsultantByClientId(id);
        clientCreateDto.setConsultants(consultants);
        return clientCreateDto;
    }


    public Long getNumberOfConsultantByClientId(Long clientId){
        Long number = userClientRepository.findNumberOfConsultantByClientId(clientId,functionConsultantsCodes);
        return number != null ? number : 0;
    }

    public List<UserDto> getConsultantByClientId(Long clientId){
        List<User> consultants = userClientRepository.findConsultantByClientId(clientId,functionConsultantsCodes);
        return UserMapper.userToDtos(consultants);
    }


    private List<UserDto> getCommercials(Long id) {
        return clientUserRepository.findCommercials(id).stream().map(UserMapper::userToDto)
                .collect(Collectors.toList());
    }

    public ClientDto createClient(ClientCreateDto clientCreateDto) {
        Client client = ClientMapper.dtoCreationToClient(clientCreateDto);
        client.setCreatedAt(LocalDate.now());
        Client clientSave = clientRepository.save(client);
        if (!ObjectUtils.isEmpty(clientCreateDto.getFile())) {
            mapFile(clientCreateDto.getFile(), clientSave, "avatar");
            clientRepository.save(clientSave);
        }
        // save clientUser for each commercial
        for (UserDto userDto : clientCreateDto.getCommercials()) {
            ClientUser clientUser = new ClientUser();
            clientUser.setId(client.getId() + "" + userDto.getId());
            clientUser.setUser(userService.findUserById(userDto.getId()));
            clientUser.setClient(clientSave);
            clientUser.setCreatedAt(LocalDate.now());
            clientUserRepository.save(clientUser);
        }
        // Save all address for client
        for (Address address : clientCreateDto.getAddress()) {
            address.setClient(client);
            addressService.createAddress(address);
        }

        createContactClient(clientCreateDto.getContacts(), client);

        return ClientMapper.clientToDto(client, null, null);
    }

    private void createContactClient(List<Contact> contacts, Client client) {
        if(areContactsNotEmpty(contacts)){
            for(Contact contact : contacts){
                Contact contactToSave = new Contact();
                contactToSave.setFirstName(contact.getFirstName());
                contactToSave.setEmail(contact.getEmail());
                contactToSave.setPhone(contact.getPhone());
                Contact savedContact = contactRepository.save(contact);
                ClientContact clientContactToSave = new ClientContact();
                clientContactToSave.setId(client.getId()+"_"+savedContact.getId());
                clientContactToSave.setClient(client);
                clientContactToSave.setContact(savedContact);
                clientContactRepository.save(clientContactToSave);
            }
        }
    }

    private static boolean areContactsNotEmpty(List<Contact> contacts) {
        return contacts != null && !contacts.isEmpty();
    }

    public ClientDto updateClient(ClientCreateDto clientCreateDto) {
        Client existingClient = Objects.requireNonNull(this.clientRepository.findById(clientCreateDto.getId()).orElse(null));

        existingClient = ClientMapper.dtoCreationToClient(clientCreateDto, existingClient);

        existingClient.setUpdatedAt(LocalDate.now());

        List<Address> currentAddress = addressService.findAllByClientId(clientCreateDto.getId());
        if (!ObjectUtils.isEmpty(clientCreateDto.getFile())) {
            mapFile(clientCreateDto.getFile(), existingClient, "avatar");
            clientRepository.save(existingClient);
        }
        // Mise à jour des adresses
        removeOrAddNewAdress(existingClient, clientCreateDto.getAddress(), currentAddress);


        List<Contact> currentContact = clientContactRepository.findContactByClientId(clientCreateDto.getId());
        removeOrAddNewContact(existingClient,clientCreateDto.getContacts(),currentContact);

        List<User> currentUser = clientUserRepository.findCommercials(clientCreateDto.getId());

        removeOrAddCommerciaux(existingClient, clientCreateDto.getCommercials(),currentUser);

        return ClientMapper.clientToDto(existingClient, null, existingClient.getNombreConsultants());
    }

    public ClientDto deleteClient(ClientCreateDto clientCreateDto) {
        Client existingClient = Objects.requireNonNull(this.clientRepository.findById(clientCreateDto.getId()).orElse(null));
        List<User> usersToDelete = clientUserRepository.findCommercials(clientCreateDto.getId());
        if(!ObjectUtils.isEmpty(usersToDelete)){
            clientUserRepository.deleteUserClientByListUser(clientCreateDto.getId(), usersToDelete);
        }
        List<Address> addresses = addressService.findAllByClientId(clientCreateDto.getId());
        if(!ObjectUtils.isEmpty(addresses)){
            addressRepository.deleteAll(addresses);
        }
        List<Contact> contacts = clientContactRepository.findContactByClientId(clientCreateDto.getId());
        deleteContactByClient(contacts, clientCreateDto.getId());
        clientRepository.delete(existingClient);
        return ClientMapper.clientToDto(existingClient, null, null);
    }

    private void deleteContactByClient(List<Contact> contacts, Long clientId) {
        if (!ObjectUtils.isEmpty(contacts)) {
            clientContactRepository.deleteContactsByClient(clientId, contacts);
        }
    }

    private void mapFile(FileDto file, Client clientSave, String typeFile) {
        if (!ObjectUtils.isEmpty(file)) {
            String fileName = FileUtils.saveFile(file, getPath(file,String.valueOf(clientSave.getId())));
            if (typeFile.equals("avatar")) {
                clientSave.setLogo(fileName);
            }
            clientRepository.save(clientSave);
        }
    }

    private String getPath(FileDto fileDto, String subFolder){
        String prefixPhoto = FileUtils.generateCode(4);
        String fileName = fileDto.getFileName() + prefixPhoto + "." + fileDto.getExtension().toLowerCase();
        return FileUtils.getSubFolderPath(Constant.FOLDER_LOGOS, subFolder + "/" + fileName);
    }


    private void removeOrAddNewAdress(Client client, List<Address> newAdress, List<Address> currentAdress) {
        if(!ObjectUtils.isEmpty(newAdress)){
            removeOrAddAdress(client, newAdress, currentAdress);
        }else {
            if(!ObjectUtils.isEmpty(currentAdress)){
                addressRepository.deleteAll(currentAdress);
            }
        }
    }

    private void removeOrAddNewContact(Client client, List<Contact> newContact, List<Contact> currentContact) {
        if(!ObjectUtils.isEmpty(newContact)){
            if(!ObjectUtils.isEmpty(currentContact)){
                List<Contact> contactToDelete = currentContact
                        .stream()
                        .filter(curAd-> newContact
                                .stream()
                                .noneMatch(newAd-> newAd.getId() != null && curAd.getId() != null && newAd.getId().equals(curAd.getId())))
                        .toList();
                List<Contact> contactToCreate = newContact
                        .stream()
                        .filter(newAd -> currentContact
                                .stream()
                                .noneMatch(currentAd -> newAd.getId()!= null && currentAd.getId() != null && newAd.getId().equals(currentAd.getId())))
                        .toList();
                createContactClient(contactToCreate,client);
                deleteContactByClient(contactToDelete,client.getId());
            }
            removeOrAddContact(client, newContact, currentContact);
        }else {
            if(!ObjectUtils.isEmpty(currentContact)){
                clientContactRepository.deleteContactsByClient(client.getId(), currentContact);
            }
        }
    }

    private void removeOrAddCommerciaux(Client client, List<UserDto> newUser, List<User> currentUser) {
        if(!ObjectUtils.isEmpty(newUser)){
            List<UserCreateDto> newUserFormatToUserCreate = new ArrayList<>();
            newUser.forEach(newUsr->{
                UserCreateDto userCreateDto = new UserCreateDto();
                userCreateDto.setId(newUsr.getId());
                newUserFormatToUserCreate.add(userCreateDto);
            });
            // supression des commerciaux
            deleteCommercial(client, newUser, currentUser);
            createCommercial(client, newUserFormatToUserCreate, currentUser);

        }else {
            if(!ObjectUtils.isEmpty(currentUser)){
                clientUserRepository.deleteUserClientByListUser(client.getId(), currentUser);
            }
        }
    }


    private void removeOrAddAdress(Client client, List<Address> newAdress, List<Address> currentAdress) {
            List<Address> adressToDelete = currentAdress
                    .stream()
                    .filter(curAd-> newAdress
                            .stream()
                            .noneMatch(newAd-> newAd.getId()!= null && curAd.getId() != null && newAd.getId().equals(curAd.getId())))
                    .toList();
            List<Address> adressToCreate = newAdress
                    .stream()
                    .filter(newAd -> currentAdress
                            .stream()
                            .noneMatch(currentAd -> newAd.getId()!= null && currentAd.getId() != null && newAd.getId().equals(currentAd.getId())))
                    .toList();
            adressToCreate.forEach(address -> address.setClient(client));
            addressRepository.saveAll(adressToCreate);
            if(!ObjectUtils.isEmpty(adressToDelete)){
                List<Address> currentUserAdress = userRepository.findAllAddress();
                List<Address> adressToDeleted = adressToDelete.stream().filter(adToDel -> currentUserAdress.stream().noneMatch(curUserAdd -> !ObjectUtils.isEmpty(curUserAdd.getId()) && !ObjectUtils.isEmpty(adToDel.getId()) && curUserAdd.getId().equals(adToDel.getId()))).toList();
              if(!ObjectUtils.isEmpty(adressToDeleted)){
                    addressRepository.deleteAll(adressToDeleted);
                }
            }
    }

    private void removeOrAddContact(Client client, List<Contact> newContact, List<Contact> currentContact) {
        List<Contact> contactToDelete = currentContact
                .stream()
                .filter(curAd-> newContact
                        .stream()
                        .noneMatch(newAd-> newAd.getId()!= null && curAd.getId() != null && newAd.getId().equals(curAd.getId())))
                .toList();
        List<Contact> contactToCreate = newContact
                .stream()
                .filter(newAd -> currentContact
                        .stream()
                        .noneMatch(currentAd -> newAd.getId()!= null && currentAd.getId() != null && newAd.getId().equals(currentAd.getId())))
                .toList();
        createContactClient(contactToCreate,client);
        deleteContactByClient(contactToDelete,client.getId());
    }

    private void deleteCommercial(Client client, List<UserDto> newUser, List<User> currentUser) {
        if(!ObjectUtils.isEmpty(currentUser)){
            List<User> usersToDelete = currentUser
                    .stream()
                    .filter(curUser-> newUser
                            .stream()
                            .noneMatch(newUs-> newUs.getId()!= null && curUser.getId() != null && newUs.getId().equals(curUser.getId())))
                    .toList();
            if(!ObjectUtils.isEmpty(usersToDelete)){
                clientUserRepository.deleteUserClientByListUser(client.getId(), usersToDelete);
            }
        }
    }

    private void createCommercial(Client client, List<UserCreateDto> newUserFormatToUserCreate, List<User> currentUser) {
        List<User> usersToCreateToEntity = new ArrayList<>();
        if(!ObjectUtils.isEmpty(currentUser)){
            // Suppression des commerciaux
            List<UserCreateDto> usersToCreateDto = newUserFormatToUserCreate
                    .stream()
                    .filter(newUs -> currentUser
                            .stream()
                            .noneMatch(currentUs -> newUs.getId()!= null && currentUs.getId() != null && newUs.getId().equals(currentUs.getId())))
                    .toList();
            usersToCreateToEntity = UserMapper.dtoCreationToUsers(usersToCreateDto);
        }else {
            usersToCreateToEntity =  UserMapper.dtoCreationToUsers(newUserFormatToUserCreate);
        }
        if(!ObjectUtils.isEmpty(usersToCreateToEntity)){
            List<ClientUser> clientUsers = new ArrayList<>();
            usersToCreateToEntity.forEach(user -> {
                ClientUser clientUser = new ClientUser();
                clientUser.setId(client.getId() + "" + user.getId());
                clientUser.setUser(user);
                clientUser.setClient(client);
                clientUser.setCreatedAt(LocalDate.now());
                clientUsers.add(clientUser);
            });
            clientUserRepository.saveAll(clientUsers);
        }

    }




}
