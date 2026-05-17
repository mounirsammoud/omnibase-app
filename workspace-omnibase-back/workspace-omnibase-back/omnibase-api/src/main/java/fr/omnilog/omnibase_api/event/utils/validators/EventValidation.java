package fr.omnilog.omnibase_api.event.utils.validators;

import fr.omnilog.omnibase_api.event.dto.EventDto;
import fr.omnilog.omnibase_api.event.entity.Event;
import fr.omnilog.omnibase_api.event.entity.EventType;
import fr.omnilog.omnibase_api.event.repository.EventRepository;
import fr.omnilog.omnibase_api.event.repository.EventTypeRepository;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

@Component
@RequiredArgsConstructor
 public class EventValidation {
     private final EventTypeRepository eventTypeRepository;
     private final EventRepository eventRepository;

    public void checkIfEventTypeIdFieldsExist(EventDto aventDto, String customMessage) {
         String defaultMessage = "Champ eventTypeId non renseigné ";
         if (aventDto == null || aventDto.getEventTypeId() == null) {
             throw new ExistingDataException(defaultMessage);
         }
     }

     public EventType checkIfIdTypeEventFieldsNotExistAndGetId(Long id) {
         String defaultMessage = "Cet ID typeEvent -> " + id + " est innexistant dans le SI";
         return eventTypeRepository.findById(id)
                 .orElseThrow(() -> new NotFoundException(defaultMessage));
     }

     public Event checkIfIdEventFieldsNotExistAndGetIt(Long id) {
         String defaultMessage = "Ce ID event -> " + id + " est innexistant dans le SI";
         return eventRepository.findByIdAndIsDeletedFalse(id)
                 .orElseThrow(() -> new NotFoundException(defaultMessage));
     }

    public void checkIfIdFieldsExist(Long id) {
        String defaultMessage = "Prière renseigner obligatoirement l'attribut id  ";
        if (ObjectUtils.isEmpty(id)) {
            throw new ExistingDataException(defaultMessage);
        }
    }

}
