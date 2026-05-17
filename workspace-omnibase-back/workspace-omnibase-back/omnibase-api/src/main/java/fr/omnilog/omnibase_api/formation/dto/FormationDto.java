package fr.omnilog.omnibase_api.formation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FormationDto {
    private Long id;
    private String titre;
    private String description;
    private String organisme;
    private String lieu;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String typeFormation;
    private String statut;
    private String createdAt;
    private String updatedAt;
    private Boolean isDeleted;
    private List<Long> participantIds;
    private List<ParticipantDto> participants;
}
