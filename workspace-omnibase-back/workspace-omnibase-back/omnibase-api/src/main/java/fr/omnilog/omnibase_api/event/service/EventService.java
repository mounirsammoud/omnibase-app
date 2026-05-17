package fr.omnilog.omnibase_api.event.service;

import fr.omnilog.omnibase_api.event.dto.EventDto;
import fr.omnilog.omnibase_api.event.entity.Event;
import fr.omnilog.omnibase_api.event.entity.EventType;
import fr.omnilog.omnibase_api.event.entity.UserEvent;
import fr.omnilog.omnibase_api.event.maper.EventMapper;
import fr.omnilog.omnibase_api.event.repository.EventRepository;
import fr.omnilog.omnibase_api.event.repository.EventTypeRepository;
import fr.omnilog.omnibase_api.event.repository.UserEventRepository;
import fr.omnilog.omnibase_api.event.utils.validators.EventValidation;
import fr.omnilog.omnibase_api.exceptions.custom_exception.BadRequestException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.utils.DateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;
    private final EventTypeRepository eventTypeRepository;
    private final UserEventRepository userEventRepository;
    private final UserRepository userRepository;
    private final EventMapper eventMapper;
    private final EventValidation eventValidation;

    @Transactional(rollbackFor = {BadRequestException.class, Exception.class})
    public EventDto create(EventDto dto)  {
            eventValidation.checkIfEventTypeIdFieldsExist(dto, "Champ eventTypeId non renseigné");
            // Verify if id exist in eventType
            EventType existingEventType = eventValidation.checkIfIdTypeEventFieldsNotExistAndGetId(dto.getEventTypeId());
            Event event = eventMapper.toEntity(dto, existingEventType);
            event.setCreatedAt(DateUtils.getCurrentDate());
            event.setIsDeleted(Boolean.FALSE);
            Event eventSaved = this.eventRepository.save(event);
            return eventMapper.toDto(eventSaved);
    }

    @Transactional(rollbackFor = { BadRequestException.class, NotFoundException.class, Exception.class})
    public EventDto  update(EventDto dto) {
        // Verify if id exist in eventType
            eventValidation.checkIfEventTypeIdFieldsExist(dto, "Champ eventTypeId non renseigné");
            // Verify if id exist in event
            Event existingEvent = eventValidation.checkIfIdEventFieldsNotExistAndGetIt(dto.getId());

            Optional<User> existingUser = this.userRepository.findByIdAndDeletedFalse(dto.getUserId());
            if (existingUser.isEmpty()) {
                throw new NotFoundException(" User id -> " + dto.getUserId() + " non trouvé dans le  SI ");
            }

            if(!dto.getName().isEmpty()){
                existingEvent.setName( dto.getName() );
            }
            if(!dto.getAddress().isEmpty()){
                existingEvent.setAddress( dto.getAddress() );
            }
            if(!dto.getOrigin().isEmpty()){
                existingEvent.setOrigin( dto.getOrigin() );
            }
            if(dto.getNumberOfParticipant() != null){
                existingEvent.setNumberOfParticipant( dto.getNumberOfParticipant() );
            }
            if ( dto.getDateEvent() != null ) {
                existingEvent.setDateEvent(dto.getDateEvent());
            }
            if(dto.getIsDeleted()!=null){
                existingEvent.setIsDeleted(dto.getIsDeleted());
            }

            existingEvent.setUpdatedAt(DateUtils.getCurrentDate());
            // Maj in BD
            Event eventSaved =  eventRepository.save(existingEvent);

        // Check and maj userEventData
        UserEvent existingUserEvent = this.userEventRepository.findByEventIdAndUserId(dto.getId(), dto.getUserId());
        if (existingUserEvent != null) {
            existingUserEvent.setIsDeleted(dto.getIsRegistered() != null && dto.getIsRegistered());
            existingUserEvent.setUpdatedAt(DateUtils.getCurrentDate());
        }else {
            existingUserEvent = new UserEvent();
            existingUserEvent.setEvent(eventSaved);
            existingUserEvent.setUser(existingUser.get());
            existingUserEvent.setIsDeleted(false);
            existingUserEvent.setCreatedAt(DateUtils.getCurrentDate());
        }
        userEventRepository.save(existingUserEvent);
        return eventMapper.toDto(eventSaved);
    }

    @Transactional(rollbackFor = {BadRequestException.class, NotFoundException.class, Exception.class})
    public void  deleteById(Long id)  {
            if (id == null) {
                throw new BadRequestException(" Prière renseigner obligatoirement l'attribut id ");
            }
            Event existingEvent = eventValidation.checkIfIdEventFieldsNotExistAndGetIt(id);
            // Maj in BD
            eventRepository.delete(existingEvent);
    }

    public List<EventDto> findAllByUserId(final Long userId) {
        List<Event> existingListEvent = this.eventRepository.findAllByIsDeletedFalseOrderByIdDesc();
        List<String>  listOfError      = Collections.synchronizedList(new ArrayList<>());
        List<EventDto> itemsDto  = eventMapper.toDtos(existingListEvent);
        itemsDto.forEach(dto -> {
            dto.setUserId(userId);
            getFullInfos(dto);
        });
        return itemsDto ;
    }

    private void getFullInfos(EventDto dto) {
        if(!ObjectUtils.isEmpty(dto.getId())){
            if(dto.getUserId() != null){
                UserEvent existingUserEvent = this.userEventRepository.findByEventIdAndUserIdAndIsDeletedFalse(dto.getId(),dto.getUserId());
                dto.setIsRegistered(existingUserEvent != null);
            }
            long numberOfMember = this.userEventRepository.countByEventIdAndIsDeletedFalse(dto.getId());
            dto.setCountParticipant(numberOfMember);
        }
    }
}
