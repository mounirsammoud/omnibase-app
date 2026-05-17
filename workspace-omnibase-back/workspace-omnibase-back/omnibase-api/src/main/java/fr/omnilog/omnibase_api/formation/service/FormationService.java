package fr.omnilog.omnibase_api.formation.service;

import fr.omnilog.omnibase_api.exceptions.custom_exception.BadRequestException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.formation.dto.FormationDto;
import fr.omnilog.omnibase_api.formation.entity.Formation;
import fr.omnilog.omnibase_api.formation.mapper.FormationMapper;
import fr.omnilog.omnibase_api.formation.repository.FormationRepository;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.utils.DateUtils;
import fr.omnilog.omnibase_api.formation.entity.StatutFormation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FormationService {

    private final FormationRepository formationRepository;
    private final FormationMapper formationMapper;
    private final UserRepository userRepository;

    public List<FormationDto> findAll() {
        List<Formation> formations = formationRepository.findAllByIsDeletedFalseOrderByIdDesc();
        formations.forEach(this::calculateStatus);
        return formationMapper.toDtos(formations);
    }

    public List<FormationDto> findAllByConsultantId(Long consultantId) {
        if (consultantId == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut consultantId");
        }
        // Validate consultant exists
        userRepository.findByIdAndDeletedFalse(consultantId)
                .orElseThrow(() -> new NotFoundException("Consultant id -> " + consultantId + " non trouvé dans le SI"));
        List<Formation> formations = formationRepository.findAllByConsultantIdAndIsDeletedFalse(consultantId);
        formations.forEach(this::calculateStatus);
        return formationMapper.toDtos(formations);
    }

    public FormationDto findById(Long id) {
        if (id == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut id");
        }
        Formation formation = formationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Formation id -> " + id + " non trouvée dans le SI"));
        calculateStatus(formation);
        return formationMapper.toDto(formation);
    }

    @Transactional(rollbackFor = {BadRequestException.class, Exception.class})
    public FormationDto create(FormationDto dto) {
        if (dto == null || ObjectUtils.isEmpty(dto.getTitre())) {
            throw new BadRequestException("Le champ titre est obligatoire");
        }
        if (dto.getDateDebut() == null || dto.getDateFin() == null) {
            throw new BadRequestException("Les dates de début et de fin sont obligatoires");
        }
        if (dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new BadRequestException("La date de fin doit être supérieure ou égale à la date de début");
        }

        Formation formation = formationMapper.toEntity(dto);
        formation.setCreatedAt(DateUtils.getCurrentDate());
        formation.setIsDeleted(false);
        calculateStatus(formation);

        if (!ObjectUtils.isEmpty(dto.getParticipantIds())) {
            List<User> participants = resolveParticipants(dto.getParticipantIds());
            formation.setParticipants(participants);
        }

        Formation saved = formationRepository.save(formation);
        return formationMapper.toDto(saved);
    }

    @Transactional(rollbackFor = {BadRequestException.class, NotFoundException.class, Exception.class})
    public FormationDto update(Long id, FormationDto dto) {
        if (id == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut id");
        }
        Formation existing = formationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Formation id -> " + id + " non trouvée dans le SI"));

        if (!ObjectUtils.isEmpty(dto.getTitre())) {
            existing.setTitre(dto.getTitre());
        }
        if (dto.getDescription() != null) {
            existing.setDescription(dto.getDescription());
        }
        if (dto.getOrganisme() != null) {
            existing.setOrganisme(dto.getOrganisme());
        }
        if (dto.getLieu() != null) {
            existing.setLieu(dto.getLieu());
        }
        if (dto.getDateDebut() != null) {
            existing.setDateDebut(dto.getDateDebut());
        }
        if (dto.getDateFin() != null) {
            existing.setDateFin(dto.getDateFin());
        }

        // Validate dates after update
        if (existing.getDateDebut() == null || existing.getDateFin() == null) {
            throw new BadRequestException("Les dates de début et de fin sont obligatoires");
        }
        if (existing.getDateFin().isBefore(existing.getDateDebut())) {
            throw new BadRequestException("La date de fin doit être supérieure ou égale à la date de début");
        }

        if (dto.getTypeFormation() != null) {
            try {
                existing.setTypeFormation(fr.omnilog.omnibase_api.formation.entity.TypeFormation.valueOf(dto.getTypeFormation()));
            } catch (IllegalArgumentException ignored) {}
        }
        if (dto.getStatut() != null) {
            try {
                existing.setStatut(fr.omnilog.omnibase_api.formation.entity.StatutFormation.valueOf(dto.getStatut()));
            } catch (IllegalArgumentException ignored) {}
        }
        if (!ObjectUtils.isEmpty(dto.getParticipantIds())) {
            existing.setParticipants(resolveParticipants(dto.getParticipantIds()));
        }

        calculateStatus(existing);

        existing.setUpdatedAt(DateUtils.getCurrentDate());
        Formation saved = formationRepository.save(existing);
        return formationMapper.toDto(saved);
    }

    @Transactional(rollbackFor = {BadRequestException.class, NotFoundException.class, Exception.class})
    public void deleteById(Long id) {
        if (id == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut id");
        }
        Formation existing = formationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Formation id -> " + id + " non trouvée dans le SI"));
        existing.setIsDeleted(true);
        existing.setDeletedAt(DateUtils.getCurrentDate());
        formationRepository.save(existing);
    }

    private List<User> resolveParticipants(List<Long> ids) {
        List<User> users = new ArrayList<>();
        for (Long userId : ids) {
            userRepository.findByIdAndDeletedFalse(userId).ifPresent(users::add);
        }
        return users;
    }

    private void calculateStatus(Formation formation) {
        if (formation.getStatut() == StatutFormation.ANNULEE) {
            return;
        }
        java.time.LocalDate now = DateUtils.getCurrentDate();
        if (formation.getDateDebut() != null && formation.getDateFin() != null) {
            if (now.isBefore(formation.getDateDebut())) {
                formation.setStatut(StatutFormation.PLANIFIEE);
            } else if (now.isAfter(formation.getDateFin())) {
                formation.setStatut(StatutFormation.TERMINEE);
            } else {
                formation.setStatut(StatutFormation.EN_COURS);
            }
        }
    }
}
