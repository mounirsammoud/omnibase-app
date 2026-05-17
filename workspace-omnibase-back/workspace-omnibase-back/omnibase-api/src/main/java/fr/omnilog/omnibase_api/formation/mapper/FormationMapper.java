package fr.omnilog.omnibase_api.formation.mapper;

import fr.omnilog.omnibase_api.formation.dto.FormationDto;
import fr.omnilog.omnibase_api.formation.dto.ParticipantDto;
import fr.omnilog.omnibase_api.formation.entity.Formation;
import fr.omnilog.omnibase_api.formation.entity.StatutFormation;
import fr.omnilog.omnibase_api.formation.entity.TypeFormation;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class FormationMapper {

    public FormationDto toDto(Formation entity) {
        if (entity == null) {
            return null;
        }
        FormationDto dto = new FormationDto();
        dto.setId(entity.getId());
        dto.setTitre(entity.getTitre());
        dto.setDescription(entity.getDescription());
        dto.setOrganisme(entity.getOrganisme());
        dto.setLieu(entity.getLieu());
        dto.setDateDebut(entity.getDateDebut());
        dto.setDateFin(entity.getDateFin());
        dto.setIsDeleted(entity.getIsDeleted());

        if (entity.getTypeFormation() != null) {
            dto.setTypeFormation(entity.getTypeFormation().name());
        }
        if (entity.getStatut() != null) {
            dto.setStatut(entity.getStatut().name());
        }
        if (entity.getCreatedAt() != null) {
            dto.setCreatedAt(DateUtils.parseLocalDateToString(entity.getCreatedAt()));
        }
        if (entity.getUpdatedAt() != null) {
            dto.setUpdatedAt(DateUtils.parseLocalDateToString(entity.getUpdatedAt()));
        }

        if (!ObjectUtils.isEmpty(entity.getParticipants())) {
            List<ParticipantDto> participantDtos = entity.getParticipants().stream()
                    .map(this::toParticipantDto)
                    .collect(Collectors.toList());
            dto.setParticipants(participantDtos);
            dto.setParticipantIds(entity.getParticipants().stream()
                    .map(User::getId)
                    .collect(Collectors.toList()));
        } else {
            dto.setParticipants(Collections.emptyList());
            dto.setParticipantIds(Collections.emptyList());
        }

        return dto;
    }

    public List<FormationDto> toDtos(List<Formation> entities) {
        if (entities == null) {
            return Collections.emptyList();
        }
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }

    public Formation toEntity(FormationDto dto) {
        if (dto == null) {
            return null;
        }
        Formation formation = new Formation();
        formation.setId(dto.getId());
        formation.setTitre(dto.getTitre());
        formation.setDescription(dto.getDescription());
        formation.setOrganisme(dto.getOrganisme());
        formation.setLieu(dto.getLieu());
        formation.setDateDebut(dto.getDateDebut());
        formation.setDateFin(dto.getDateFin());
        formation.setIsDeleted(dto.getIsDeleted() != null ? dto.getIsDeleted() : false);

        if (dto.getTypeFormation() != null && !dto.getTypeFormation().isBlank()) {
            try {
                formation.setTypeFormation(TypeFormation.valueOf(dto.getTypeFormation()));
            } catch (IllegalArgumentException ignored) {}
        }
        if (dto.getStatut() != null && !dto.getStatut().isBlank()) {
            try {
                formation.setStatut(StatutFormation.valueOf(dto.getStatut()));
            } catch (IllegalArgumentException ignored) {}
        }

        return formation;
    }

    private ParticipantDto toParticipantDto(User user) {
        ParticipantDto p = new ParticipantDto();
        p.setId(user.getId());
        p.setFullName(
            (user.getFirstName() != null ? user.getFirstName() : "") +
            " " +
            (user.getLastName() != null ? user.getLastName() : "")
        );
        p.setEmail(user.getEmail());
        return p;
    }
}
