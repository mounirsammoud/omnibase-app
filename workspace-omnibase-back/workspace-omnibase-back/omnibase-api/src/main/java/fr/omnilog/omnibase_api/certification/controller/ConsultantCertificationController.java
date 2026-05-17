package fr.omnilog.omnibase_api.certification.controller;

import fr.omnilog.omnibase_api.certification.dto.CertificationDto;
import fr.omnilog.omnibase_api.certification.dto.CertificationFromFormationDto;
import fr.omnilog.omnibase_api.certification.service.CertificationService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Consultant-scoped Certification endpoints.
 * Certifications are managed inside consultant profiles,
 * not as independent top-level modules.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/consultants/{consultantId}/certifications")
public class ConsultantCertificationController {

    private static final Logger LOGGER = LogManager.getLogger(ConsultantCertificationController.class);
    private final CertificationService certificationService;

    @GetMapping
    public ResponseEntity<Object> findAllByConsultant(@PathVariable Long consultantId) {
        try {
            List<CertificationDto> response = certificationService.findAllByConsultantId(consultantId);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("findAllByConsultant certifications error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<Object> create(@PathVariable Long consultantId, @RequestBody CertificationDto dto) {
        try {
            // Always bind the consultantId from the path
            dto.setConsultantId(consultantId);
            CertificationDto response = certificationService.create(dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("create certification for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{certificationId}")
    public ResponseEntity<Object> update(
            @PathVariable Long consultantId,
            @PathVariable Long certificationId,
            @RequestBody CertificationDto dto) {
        try {
            dto.setConsultantId(consultantId);
            CertificationDto response = certificationService.update(certificationId, dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("update certification for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{certificationId}")
    public ResponseEntity<Object> delete(
            @PathVariable Long consultantId,
            @PathVariable Long certificationId) {
        try {
            certificationService.deleteById(certificationId);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("delete certification for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{certificationId}")
    public ResponseEntity<Object> findById(
            @PathVariable Long consultantId,
            @PathVariable Long certificationId) {
        try {
            CertificationDto response = certificationService.findById(certificationId);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("findById certification for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Create a certification automatically from a completed formation.
     * POST /consultants/{consultantId}/certifications/from-formation
     */
    @PostMapping("/from-formation")
    public ResponseEntity<Object> createFromFormation(
            @PathVariable Long consultantId,
            @RequestBody CertificationFromFormationDto dto) {
        try {
            dto.setConsultantId(consultantId);
            CertificationDto response = certificationService.createFromFormation(dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("createFromFormation certification for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
