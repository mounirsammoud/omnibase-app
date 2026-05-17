package fr.omnilog.omnibase_api.event.maper;

import fr.omnilog.omnibase_api.event.dto.EventDto;
import fr.omnilog.omnibase_api.event.entity.Event;
import fr.omnilog.omnibase_api.event.entity.EventType;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class EventMapper {


    public EventDto toDto(Event entity)  {
        if (entity == null) {
            return null;
        }

        EventDto eventDto = new EventDto();

        if (entity.getCreatedAt() != null) {
            eventDto.setCreatedAt(DateUtils.parseLocalDateToString(entity.getCreatedAt()));
        }
        if (entity.getUpdatedAt() != null) {
            eventDto.setUpdatedAt(DateUtils.parseLocalDateToString(entity.getUpdatedAt()));
        }
        if (entity.getDeletedAt() != null) {
            eventDto.setDeletedAt(DateUtils.parseLocalDateToString(entity.getDeletedAt()));
        }
        eventDto.setId(entity.getId());
        eventDto.setName(entity.getName());
        eventDto.setAddress(entity.getAddress());
        eventDto.setOrigin(entity.getOrigin());

        if (entity.getDateEvent() != null) {
            eventDto.setDateEvent(entity.getDateEvent());
        }

        if (entity.getEventType() != null) {
            EventType eventType = entity.getEventType();
            eventDto.setEventTypeName(eventType.getName());
            eventDto.setEventTypeId(eventType.getId());
        }

        eventDto.setNumberOfParticipant(entity.getNumberOfParticipant());
        eventDto.setCreatedBy(entity.getCreatedBy());
        eventDto.setUpdatedBy(entity.getUpdatedBy());
        eventDto.setIsDeleted(entity.getIsDeleted());

        return eventDto;
    }


    public List<EventDto> toDtos(List<Event> entities)  {
        if (entities == null) {
            return null;
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }


    public Event toEntity(EventDto dto, EventType eventType) {
        if (dto == null && eventType == null) {
            return null;
        }

        Event event = new Event();

        if (dto != null) {
            event.setId(dto.getId());

            event.setName(dto.getName());
            event.setAddress(dto.getAddress());
            event.setOrigin(dto.getOrigin());
            event.setNumberOfParticipant(dto.getNumberOfParticipant());
            if (dto.getDateEvent() != null) {
                event.setDateEvent(dto.getDateEvent());
            }
            if (dto.getCreatedAt() != null) {
                event.setCreatedAt(DateUtils.parseToLocalDate(dto.getCreatedAt()));
            }
            if (dto.getUpdatedAt() != null) {
                event.setUpdatedAt(DateUtils.parseToLocalDate(dto.getUpdatedAt()));
            }
            if (dto.getDeletedAt() != null) {
                event.setDeletedAt(DateUtils.parseToLocalDate(dto.getDeletedAt()));
            }
            event.setCreatedBy(dto.getCreatedBy());
            event.setUpdatedBy(dto.getUpdatedBy());
            event.setIsDeleted(dto.getIsDeleted());
        }
        event.setEventType(eventType);

        return event;
    }


}
