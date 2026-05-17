package fr.omnilog.omnibase_api.event.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Data
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class EventDto {
    private Long id;
    private String name;
    private String origin;
    private String address;
    private LocalDate dateEvent;
    private Integer numberOfParticipant;
    private Long countParticipant;
    private String createdAt;
    private String updatedAt;
    private String deletedAt;
    private Integer createdBy;
    private Integer updatedBy;
    private Boolean isDeleted;
    private Boolean isRegistered;
    private Long eventTypeId;
    private String eventTypeName;
    private Long userId;
}
