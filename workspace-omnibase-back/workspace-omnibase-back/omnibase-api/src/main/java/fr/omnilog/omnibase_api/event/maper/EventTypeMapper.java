package fr.omnilog.omnibase_api.event.maper;

import fr.omnilog.omnibase_api.event.dto.EventTypeDto;
import fr.omnilog.omnibase_api.event.entity.EventType;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class EventTypeMapper {

    public EventTypeDto toDto(EventType entity)  {
        if (entity == null) {
            return null;
        }

        EventTypeDto eventTypDto = new EventTypeDto();

        eventTypDto.setId(entity.getId());
        eventTypDto.setName(entity.getName());

        return eventTypDto;
    }

    public List<EventTypeDto> toDtos(List<EventType> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public EventType toEntity(EventTypeDto dto) {
        if (dto == null) {
            return null;
        }

        EventType eventType = new EventType();

        eventType.setId(dto.getId());
        eventType.setName(dto.getName());
        return eventType;
    }


}
