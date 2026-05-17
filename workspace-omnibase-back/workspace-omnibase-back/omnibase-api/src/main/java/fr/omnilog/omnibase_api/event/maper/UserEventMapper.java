package fr.omnilog.omnibase_api.event.maper;

import fr.omnilog.omnibase_api.event.dto.UserEventDto;
import fr.omnilog.omnibase_api.event.entity.Event;
import fr.omnilog.omnibase_api.event.entity.UserEvent;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserEventMapper {

    public UserEventDto toDto(UserEvent entity) {
        if (entity == null) {
            return null;
        }

        UserEventDto dto = new UserEventDto();

        if (entity.getCreatedAt() != null) {
            dto.setCreatedAt(DateUtils.parseLocalDateToString(entity.getCreatedAt()));
        }
        if (entity.getUpdatedAt() != null) {
            dto.setUpdatedAt(DateUtils.parseLocalDateToString(entity.getUpdatedAt()));
        }
        if (entity.getDeletedAt() != null) {
            dto.setDeletedAt(DateUtils.parseLocalDateToString(entity.getDeletedAt()));
        }
        dto.setId(entity.getId());

        if (entity.getEvent() != null) {
            Event event = entity.getEvent();
            dto.setEventId(event.getId());
            dto.setEventName(event.getName());
        }

        if (entity.getUser() != null) {
            User user = entity.getUser();
            dto.setUserId(user.getId());
            dto.setUserFirstName(user.getFirstName());
            dto.setUserLastName(user.getLastName());
            dto.setUserAvatar(user.getAvatar());
        }
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setIsDeleted(entity.getIsDeleted());

        return dto;
    }

    public List<UserEventDto> toDtos(List<UserEvent> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public UserEvent toEntity(UserEventDto dto, Event event, User user) throws ParseException {
        if (dto == null && event == null && user == null) {
            return null;
        }

        UserEvent userEvent = new UserEvent();

        if (dto != null) {
            userEvent.setId(dto.getId());
            userEvent.setDescription(dto.getDescription());

            if (dto.getCreatedAt() != null) {
                userEvent.setCreatedAt(DateUtils.parseToLocalDate(dto.getCreatedAt()));
            }
            if (dto.getUpdatedAt() != null) {
                userEvent.setUpdatedAt(DateUtils.parseToLocalDate(dto.getUpdatedAt()));
            }
            if (dto.getDeletedAt() != null) {
                userEvent.setDeletedAt(DateUtils.parseToLocalDate(dto.getDeletedAt()));
            }

            userEvent.setCreatedBy(dto.getCreatedBy());
            userEvent.setUpdatedBy(dto.getUpdatedBy());
            userEvent.setIsDeleted(dto.getIsDeleted());
        }
        userEvent.setEvent(event);
        userEvent.setUser(user);
        return userEvent;
    }


}
