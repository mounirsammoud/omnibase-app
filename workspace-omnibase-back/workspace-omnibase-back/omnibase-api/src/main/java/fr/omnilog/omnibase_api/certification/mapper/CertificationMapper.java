package fr.omnilog.omnibase_api.certification.mapper;

import fr.omnilog.omnibase_api.certification.dto.CertificationDto;
import fr.omnilog.omnibase_api.certification.entity.Certification;
import fr.omnilog.omnibase_api.certification.entity.StatutCertification;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CertificationMapper {

    public CertificationDto toDto(Certification entity) {
        if (entity == null) {
            return null;
        }
        CertificationDto dto = new CertificationDto();
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        dto.setOrganisme(entity.getOrganisme());
        dto.setDateObtention(entity.getDateObtention());
        dto.setDateExpiration(entity.getDateExpiration());
        dto.setIsDeleted(entity.getIsDeleted());
        dto.setFichier(entity.getFichier());

        if (entity.getStatut() != null) {
            dto.setStatut(entity.getStatut().name());
        }
        if (entity.getCreatedAt() != null) {
            dto.setCreatedAt(DateUtils.parseLocalDateToString(entity.getCreatedAt()));
        }
        if (entity.getUpdatedAt() != null) {
            dto.setUpdatedAt(DateUtils.parseLocalDateToString(entity.getUpdatedAt()));
        }
        if (entity.getConsultant() != null) {
            dto.setConsultantId(entity.getConsultant().getId());
            dto.setConsultantFullName(
                (entity.getConsultant().getFirstName() != null ? entity.getConsultant().getFirstName() : "") +
                " " +
                (entity.getConsultant().getLastName() != null ? entity.getConsultant().getLastName() : "")
            );
        }
        if (entity.getFormation() != null) {
            dto.setFormationId(entity.getFormation().getId());
            dto.setFormationTitre(entity.getFormation().getTitre());
        }
        return dto;
    }

    public List<CertificationDto> toDtos(List<Certification> entities) {
        if (entities == null) {
            return Collections.emptyList();
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public Certification toEntity(CertificationDto dto) {
        if (dto == null) {
            return null;
        }
        Certification cert = new Certification();
        cert.setId(dto.getId());
        cert.setNom(dto.getNom());
        cert.setOrganisme(dto.getOrganisme());
        cert.setDateObtention(dto.getDateObtention());
        cert.setDateExpiration(dto.getDateExpiration());
        cert.setFichier(dto.getFichier());
        cert.setIsDeleted(dto.getIsDeleted() != null ? dto.getIsDeleted() : false);

        if (dto.getStatut() != null && !dto.getStatut().isBlank()) {
            try {
                cert.setStatut(StatutCertification.valueOf(dto.getStatut()));
            } catch (IllegalArgumentException ignored) {}
        }
        return cert;
    }
}
