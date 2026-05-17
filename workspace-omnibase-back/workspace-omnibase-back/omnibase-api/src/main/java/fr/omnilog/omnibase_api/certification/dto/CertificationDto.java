package fr.omnilog.omnibase_api.certification.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CertificationDto {
    private Long id;
    private String nom;
    private String organisme;
    private LocalDate dateObtention;
    private LocalDate dateExpiration;
    private String statut;
    private Long consultantId;
    private String consultantFullName;
    private Long formationId;
    private String formationTitre;
    private String fichier;
    private String createdAt;
    private String updatedAt;
    private Boolean isDeleted;
}
