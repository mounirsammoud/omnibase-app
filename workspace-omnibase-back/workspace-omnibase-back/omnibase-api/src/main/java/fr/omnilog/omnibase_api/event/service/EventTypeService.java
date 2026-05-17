package fr.omnilog.omnibase_api.event.service;

import fr.omnilog.omnibase_api.event.dto.EventTypeDto;
import fr.omnilog.omnibase_api.event.maper.EventTypeMapper;
import fr.omnilog.omnibase_api.event.entity.EventType;
import fr.omnilog.omnibase_api.event.repository.EventTypeRepository;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventTypeService {

    private final EventTypeRepository eventTypeRepository;
    private final EventTypeMapper eventTypeMapper;


    @Transactional(rollbackFor = { NotFoundException.class, Exception.class})
    public EventTypeDto create(EventTypeDto eventTypeDto) {
            EventType eventType = eventTypeMapper.toEntity(eventTypeDto);
            EventType eventTypeSaved = this.eventTypeRepository.save(eventType);
            return eventTypeMapper.toDto(eventTypeSaved);
    }

    @Transactional(rollbackFor = { NotFoundException.class, Exception.class})
    public EventTypeDto update(EventTypeDto dto) throws Exception {

            if (dto.getId() == null) {
                throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
            }

            // Vérifier si l'ID existe dans eventType
            Optional<EventType> existingEvent = eventTypeRepository.findById(dto.getId());
            if(existingEvent.isEmpty()){
                throw new NotFoundException(" ID -> "+dto.getId()+" non trouvé dans le  SI ");
            }
            EventType _existingEvent = existingEvent.get();
            if(!dto.getName().isEmpty()){
                _existingEvent.setName( dto.getName() );
            }
            // Mise à jour en base de données
            EventType eventTypeSaved = eventTypeRepository.save(_existingEvent);
            return eventTypeMapper.toDto(eventTypeSaved);
    }

    @Transactional(rollbackFor = { NotFoundException.class, Exception.class})
    public void deleteById(Long id) throws Exception {
        if (id == null) {
            throw new NotFoundException(" Prière renseigner obligatoirement l'attribut id ");
        }
            // Verify if id exist in eventType
        Optional<EventType> existingEvent = eventTypeRepository.findById(id);
        if(existingEvent.isEmpty()){
            throw new NotFoundException(" id -> "+id+" non trouvé dans le  SI ");
        }
            // Maj in BD
        eventTypeRepository.delete(existingEvent.get());
    }



    public List<EventTypeDto> findAll()  {
            List<EventType> existingListEventType = this.eventTypeRepository.findAll();
            return  eventTypeMapper.toDtos(existingListEventType);
    }

}
