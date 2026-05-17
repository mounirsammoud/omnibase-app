package fr.omnilog.omnibase_api.formation.controller;

import fr.omnilog.omnibase_api.formation.dto.FormationDto;
import fr.omnilog.omnibase_api.formation.service.FormationService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Consultant-scoped Formation endpoints.
 * Formation and Certification are now managed inside consultant profiles,
 * not as independent top-level modules.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/consultants/{consultantId}/formations")
public class ConsultantFormationController {

    private static final Logger LOGGER = LogManager.getLogger(ConsultantFormationController.class);
    private final FormationService formationService;

    @GetMapping
    public ResponseEntity<Object> findAllByConsultant(@PathVariable Long consultantId) {
        try {
            List<FormationDto> response = formationService.findAllByConsultantId(consultantId);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("findAllByConsultant formations error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<Object> create(@PathVariable Long consultantId, @RequestBody FormationDto dto) {
        try {
            // Ensure the consultant is added as participant
            if (dto.getParticipantIds() == null) {
                dto.setParticipantIds(new java.util.ArrayList<>());
            }
            if (!dto.getParticipantIds().contains(consultantId)) {
                dto.getParticipantIds().add(consultantId);
            }
            FormationDto response = formationService.create(dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("create formation for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{formationId}")
    public ResponseEntity<Object> update(
            @PathVariable Long consultantId,
            @PathVariable Long formationId,
            @RequestBody FormationDto dto) {
        try {
            FormationDto response = formationService.update(formationId, dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("update formation for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{formationId}")
    public ResponseEntity<Object> delete(
            @PathVariable Long consultantId,
            @PathVariable Long formationId) {
        try {
            formationService.deleteById(formationId);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("delete formation for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{formationId}")
    public ResponseEntity<Object> findById(
            @PathVariable Long consultantId,
            @PathVariable Long formationId) {
        try {
            FormationDto response = formationService.findById(formationId);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("findById formation for consultant error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
