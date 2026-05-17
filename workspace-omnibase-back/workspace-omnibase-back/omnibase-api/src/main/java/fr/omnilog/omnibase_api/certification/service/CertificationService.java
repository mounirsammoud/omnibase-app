package fr.omnilog.omnibase_api.certification.service;

import fr.omnilog.omnibase_api.certification.dto.CertificationDto;
import fr.omnilog.omnibase_api.certification.dto.CertificationFromFormationDto;
import fr.omnilog.omnibase_api.certification.entity.Certification;
import fr.omnilog.omnibase_api.certification.entity.StatutCertification;
import fr.omnilog.omnibase_api.certification.mapper.CertificationMapper;
import fr.omnilog.omnibase_api.certification.repository.CertificationRepository;
import fr.omnilog.omnibase_api.exceptions.custom_exception.BadRequestException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.formation.entity.Formation;
import fr.omnilog.omnibase_api.formation.entity.StatutFormation;
import fr.omnilog.omnibase_api.formation.repository.FormationRepository;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.user.repository.UserRepository;
import fr.omnilog.omnibase_api.utils.DateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CertificationService {

    private final CertificationRepository certificationRepository;
    private final CertificationMapper certificationMapper;
    private final UserRepository userRepository;
    private final FormationRepository formationRepository;

    public List<CertificationDto> findAll() {
        List<Certification> certifications = certificationRepository.findAllByIsDeletedFalseOrderByIdDesc();
        certifications.forEach(this::calculateStatus);
        return certificationMapper.toDtos(certifications);
    }

    public List<CertificationDto> findAllByConsultantId(Long consultantId) {
        if (consultantId == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut consultantId");
        }
        userRepository.findByIdAndDeletedFalse(consultantId)
                .orElseThrow(() -> new NotFoundException("Consultant id -> " + consultantId + " non trouvé dans le SI"));
        List<Certification> certifications = certificationRepository.findAllByConsultantIdAndIsDeletedFalseOrderByIdDesc(consultantId);
        certifications.forEach(this::calculateStatus);
        return certificationMapper.toDtos(certifications);
    }

    public CertificationDto findById(Long id) {
        if (id == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut id");
        }
        Certification cert = certificationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Certification id -> " + id + " non trouvée dans le SI"));
        calculateStatus(cert);
        return certificationMapper.toDto(cert);
    }

    @Transactional(rollbackFor = {BadRequestException.class, Exception.class})
    public CertificationDto create(CertificationDto dto) {
        if (dto == null || ObjectUtils.isEmpty(dto.getNom())) {
            throw new BadRequestException("Le champ nom est obligatoire");
        }
        if (dto.getConsultantId() == null) {
            throw new BadRequestException("Le champ consultantId est obligatoire");
        }
        if (dto.getDateObtention() == null) {
            throw new BadRequestException("La date d'obtention est obligatoire");
        }
        if (dto.getDateExpiration() != null && dto.getDateExpiration().isBefore(dto.getDateObtention())) {
            throw new BadRequestException("La date d'expiration doit être supérieure ou égale à la date d'obtention");
        }

        User consultant = userRepository.findByIdAndDeletedFalse(dto.getConsultantId())
                .orElseThrow(() -> new NotFoundException("Consultant id -> " + dto.getConsultantId() + " non trouvé dans le SI"));

        Certification cert = certificationMapper.toEntity(dto);
        cert.setConsultant(consultant);
        cert.setCreatedAt(DateUtils.getCurrentDate());
        cert.setIsDeleted(false);
        calculateStatus(cert);

        // Optional: link to formation
        if (dto.getFormationId() != null) {
            Formation formation = formationRepository.findByIdAndIsDeletedFalse(dto.getFormationId())
                    .orElseThrow(() -> new NotFoundException("Formation id -> " + dto.getFormationId() + " non trouvée dans le SI"));
            cert.setFormation(formation);
        }

        Certification saved = certificationRepository.save(cert);
        return certificationMapper.toDto(saved);
    }

    @Transactional(rollbackFor = {BadRequestException.class, NotFoundException.class, Exception.class})
    public CertificationDto update(Long id, CertificationDto dto) {
        if (id == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut id");
        }
        Certification existing = certificationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Certification id -> " + id + " non trouvée dans le SI"));

        if (!ObjectUtils.isEmpty(dto.getNom())) {
            existing.setNom(dto.getNom());
        }
        if (dto.getOrganisme() != null) {
            existing.setOrganisme(dto.getOrganisme());
        }
        if (dto.getDateObtention() != null) {
            existing.setDateObtention(dto.getDateObtention());
        }
        if (dto.getDateExpiration() != null) {
            existing.setDateExpiration(dto.getDateExpiration());
        }

        // Validate dates
        if (existing.getDateObtention() == null) {
            throw new BadRequestException("La date d'obtention est obligatoire");
        }
        if (existing.getDateExpiration() != null && existing.getDateExpiration().isBefore(existing.getDateObtention())) {
            throw new BadRequestException("La date d'expiration doit être supérieure ou égale à la date d'obtention");
        }

        if (dto.getStatut() != null) {
            try {
                existing.setStatut(StatutCertification.valueOf(dto.getStatut()));
            } catch (IllegalArgumentException ignored) {}
        }
        if (dto.getFichier() != null) {
            existing.setFichier(dto.getFichier());
        }

        calculateStatus(existing);

        existing.setUpdatedAt(DateUtils.getCurrentDate());
        Certification saved = certificationRepository.save(existing);
        return certificationMapper.toDto(saved);
    }

    @Transactional(rollbackFor = {BadRequestException.class, NotFoundException.class, Exception.class})
    public void deleteById(Long id) {
        if (id == null) {
            throw new BadRequestException("Prière renseigner obligatoirement l'attribut id");
        }
        Certification existing = certificationRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Certification id -> " + id + " non trouvée dans le SI"));
        existing.setIsDeleted(true);
        existing.setDeletedAt(DateUtils.getCurrentDate());
        certificationRepository.save(existing);
    }

    /**
     * Creates a certification from a completed formation.
     * Validates:
     * - Formation exists and status == TERMINEE
     * - Consultant exists and is a participant
     * - No duplicate certification for this consultant+formation
     * - dateExpiration > dateObtention
     */
    @Transactional(rollbackFor = {BadRequestException.class, NotFoundException.class, Exception.class})
    public CertificationDto createFromFormation(CertificationFromFormationDto dto) {
        if (dto == null || ObjectUtils.isEmpty(dto.getNom())) {
            throw new BadRequestException("Le champ nom est obligatoire");
        }
        if (dto.getFormationId() == null) {
            throw new BadRequestException("Le champ formationId est obligatoire");
        }
        if (dto.getConsultantId() == null) {
            throw new BadRequestException("Le champ consultantId est obligatoire");
        }

        // Validate formation exists
        Formation formation = formationRepository.findByIdAndIsDeletedFalse(dto.getFormationId())
                .orElseThrow(() -> new NotFoundException("Formation id -> " + dto.getFormationId() + " non trouvée dans le SI"));

        // Validate formation status is TERMINEE
        if (formation.getStatut() != StatutFormation.TERMINEE) {
            throw new BadRequestException("La formation doit être terminée pour générer une certification. Statut actuel : " + formation.getStatut());
        }

        // Validate consultant exists
        User consultant = userRepository.findByIdAndDeletedFalse(dto.getConsultantId())
                .orElseThrow(() -> new NotFoundException("Consultant id -> " + dto.getConsultantId() + " non trouvé dans le SI"));

        // Validate consultant is a participant of this formation
        boolean isParticipant = formation.getParticipants().stream()
                .anyMatch(p -> p.getId().equals(dto.getConsultantId()));
        if (!isParticipant) {
            throw new BadRequestException("Le consultant n'est pas un participant de cette formation");
        }

        // Check for duplicate
        Optional<Certification> existingCert = certificationRepository
                .findByConsultantIdAndFormationIdAndIsDeletedFalse(dto.getConsultantId(), dto.getFormationId());
        if (existingCert.isPresent()) {
            throw new BadRequestException("Une certification existe déjà pour ce consultant et cette formation");
        }

        // Validate dates
        if (dto.getDateObtention() != null && dto.getDateExpiration() != null
                && dto.getDateExpiration().isBefore(dto.getDateObtention())) {
            throw new BadRequestException("La date d'expiration doit être postérieure à la date d'obtention");
        }

        // Build certification
        Certification cert = new Certification();
        cert.setNom(dto.getNom());
        cert.setOrganisme(dto.getOrganisme() != null ? dto.getOrganisme() : formation.getOrganisme());
        cert.setDateObtention(dto.getDateObtention());
        cert.setDateExpiration(dto.getDateExpiration());
        cert.setConsultant(consultant);
        cert.setFormation(formation);
        cert.setIsDeleted(false);
        cert.setCreatedAt(DateUtils.getCurrentDate());

        if (dto.getStatut() != null && !dto.getStatut().isBlank()) {
            try {
                cert.setStatut(StatutCertification.valueOf(dto.getStatut()));
            } catch (IllegalArgumentException ignored) {
                cert.setStatut(StatutCertification.VALIDE);
            }
        } else {
            cert.setStatut(StatutCertification.VALIDE);
        }

        calculateStatus(cert);
        Certification saved = certificationRepository.save(cert);
        return certificationMapper.toDto(saved);
    }

    private void calculateStatus(Certification certification) {
        if (certification.getStatut() == StatutCertification.ANNULEE) {
            return;
        }
        java.time.LocalDate now = DateUtils.getCurrentDate();
        if (certification.getDateObtention() != null) {
            if (now.isBefore(certification.getDateObtention())) {
                certification.setStatut(StatutCertification.EN_ATTENTE);
            } else if (certification.getDateExpiration() != null && now.isAfter(certification.getDateExpiration())) {
                certification.setStatut(StatutCertification.EXPIREE);
            } else {
                certification.setStatut(StatutCertification.VALIDE);
            }
        }
    }
}
