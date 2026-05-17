package fr.omnilog.omnibase_api.event.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class UserEventDto {

    private Long id;
    private String description;
    private String createdAt;
    private String updatedAt;
    private String deletedAt;
    private Integer createdBy;
    private Integer updatedBy;
    private Boolean isDeleted;

    //----------------------------------------------------------------------
    // ENTITY LINKS ( RELATIONSHIP )
    //----------------------------------------------------------------------

    private Long userId;
    private String userFirstName;
    private String userLastName;
    private String userAvatar;

    private Long eventId;
    private String eventName;
}
