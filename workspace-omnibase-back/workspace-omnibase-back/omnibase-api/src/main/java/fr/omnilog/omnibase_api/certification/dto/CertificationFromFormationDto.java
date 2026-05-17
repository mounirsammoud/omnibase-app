package fr.omnilog.omnibase_api.certification.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CertificationFromFormationDto {
    private Long formationId;
    private Long consultantId;
    private String nom;
    private String organisme;
    private LocalDate dateObtention;
    private LocalDate dateExpiration;
    private String statut;
}
