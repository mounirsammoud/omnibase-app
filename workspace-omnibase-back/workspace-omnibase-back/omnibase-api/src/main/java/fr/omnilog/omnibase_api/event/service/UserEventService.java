package fr.omnilog.omnibase_api.event.service;

import fr.omnilog.omnibase_api.event.dto.UserEventDto;
import fr.omnilog.omnibase_api.event.entity.UserEvent;
import fr.omnilog.omnibase_api.event.maper.UserEventMapper;
import fr.omnilog.omnibase_api.event.repository.EventRepository;
import fr.omnilog.omnibase_api.event.repository.UserEventRepository;
import fr.omnilog.omnibase_api.event.utils.validators.EventValidation;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserEventService {
    private final EventRepository eventRepository;
    private final UserEventRepository userEventRepository;
    private final UserEventMapper userEventMapper;
    private final EventValidation eventValidation;

    public List<UserEventDto> findEventsById(Long id) {
        eventValidation.checkIfIdFieldsExist(id);
        eventValidation.checkIfIdEventFieldsNotExistAndGetIt(id);
        // Verify if id exist in idEvent
        List<UserEvent> existingUserEvent = this.userEventRepository.findByEventIdAndIsDeletedFalse(id);
        if (existingUserEvent == null) {
            throw new NotFoundException(" id -> " + id + " non trouvé dans le  SI ");
        }
        return userEventMapper.toDtos(existingUserEvent);
    }

}
