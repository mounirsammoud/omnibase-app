package fr.omnilog.omnibase_api.user.service;

import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.client.repository.ClientRepository;
import fr.omnilog.omnibase_api.client.repository.ClientUserRepository;
import fr.omnilog.omnibase_api.user.dto.CreateUpdateDirectionDto;
import fr.omnilog.omnibase_api.user.dto.GetDirectionDto;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.entity.Function;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.mapper.DirectionMapper;
import fr.omnilog.omnibase_api.user.repository.FunctionRepository;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.utils.DateUtils;
import fr.omnilog.omnibase_api.utils.FileUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class DirectionService {

    private final UserRepository userRepository;
    private final FunctionRepository functionRepository;
    private final DirectionMapper directionMapper;
    private final UserService userService;
    private final ClientUserRepository clientUserRepository;

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public GetDirectionDto create(CreateUpdateDirectionDto dto) throws NotFoundException {

        Optional<Function> existingFunction = functionRepository.findById(dto.functionId());
        if(existingFunction.isEmpty()){
            throw new NotFoundException("veuillez renseigner une fonction existante svp");
        }
        User direction = directionMapper.createToDirection(dto,existingFunction.get());
        direction.setCreatedAt(DateUtils.getCurrentDate());
        direction.setDeleted(false);

        User directionToSave = userRepository.save(direction);
        mapPhoto(dto, directionToSave);

        return directionMapper.toGetDirection(directionToSave,null,null);

    }


    private void mapPhoto(CreateUpdateDirectionDto dto, User user) {
        if (dto.photo() != null) {
            String fileName = FileUtils.saveFile(dto.photo(),  userService.getPath(dto.photo(), String.valueOf(user.getId())));
            user.setAvatar(fileName);
            userRepository.save(user);
        }
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public GetDirectionDto update(final Long id , CreateUpdateDirectionDto dto) throws Exception {
        if (id == null) {
            throw new NotFoundException("Prière renseigner obligatoirement l'attribut id ");
        }

        Optional<User> existingDirection = userRepository.findByIdAndDeletedFalse(id);
        if(existingDirection.isEmpty()){
            throw new NotFoundException(" id -> "+ id +" non trouvé dans le  SI ");
        }

        User direction = existingDirection.get();

        updateRoleWhenRoleIdProvided(dto, direction);

        if(DateUtils.isNotBlank(dto.nom())){
            direction.setFirstName( dto.nom());
        }
        if(DateUtils.isNotBlank(dto.prenoms())){
            direction.setLastName(dto.prenoms() );
        }
        if(DateUtils.isNotBlank(dto.email())) {
            direction.setEmail(dto.email());
        }
        if (!ObjectUtils.isEmpty(dto.photo())) {
            mapPhoto(dto, direction);
        }

        direction.setUpdatedAt(DateUtils.getCurrentDate());

        User savedDirection = userRepository.save(direction);

        return directionMapper.toGetDirection(savedDirection,null,null);
    }

    private void updateRoleWhenRoleIdProvided(CreateUpdateDirectionDto dto, User existingDirection) {
        if(dto.functionId() != null){
            Optional<Function> existingFunction = functionRepository.findById(dto.functionId());
            if(existingFunction.isEmpty()){
                throw new NotFoundException(" Fonction id -> " + dto.functionId() + " non trouvé dans le  SI ");
            }
            existingDirection.setFunction(existingFunction.get());
        }
    }

    @Transactional(rollbackFor = { RuntimeException.class, Exception.class, ParseException.class})
    public void deleteById(Long id) throws Exception {
        if (id == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
        }

        Optional<User> existingDirection = userRepository.findByIdAndDeletedFalse(id);
        if(existingDirection.isEmpty()){
            throw new NotFoundException(" id -> "+id+" non trouvé dans le  SI ");
        }
        userRepository.delete(existingDirection.get());
    }

    public List<GetDirectionDto> findAllDirections(List<String> code) {
        List<GetDirectionDto> usersToReturn = new ArrayList<>();

        List<User> existingDirections = userRepository.findByDeletedFalseAndFunctionCodeNotInOrderByIdDesc(code);
        for(User user : existingDirections){
            usersToReturn.add(findOneDirection(user.getId()));
        }

        return usersToReturn;
    }

    public GetDirectionDto findOneDirection(final Long id) {
        User existingDirection = userRepository.findByIdAndDeletedFalse(id).orElse(null);
        if (existingDirection == null) {
            return null;
        }

        List<User> consultantsSuivis = userRepository.findByManagerIdAndDeletedFalse(existingDirection.getId())
                .orElse(new java.util.ArrayList<>());

        List<Client> clients = clientUserRepository.findByUserId(existingDirection.getId());
        if (clients == null) {
            clients = new java.util.ArrayList<>();
        }

        return directionMapper.toGetDirection(existingDirection, DirectionMapper.toConsultantSuivis(consultantsSuivis), clients);
    }

}
