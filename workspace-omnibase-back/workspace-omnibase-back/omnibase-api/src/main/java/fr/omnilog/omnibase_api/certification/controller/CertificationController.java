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

@RestController
@RequiredArgsConstructor
@RequestMapping("/certifications")
public class CertificationController {

    private static final Logger LOGGER = LogManager.getLogger(CertificationController.class);
    private final CertificationService certificationService;

    @GetMapping
    public ResponseEntity<Object> findAll() {
        try {
            List<CertificationDto> response = certificationService.findAll();
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("findAll certifications error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        try {
            CertificationDto response = certificationService.findById(id);
            if (response == null) {
                return new ResponseEntity<>("Certification non trouvée", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("findById certification error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody CertificationDto dto) {
        try {
            CertificationDto response = certificationService.create(dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("create certification error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateById(@PathVariable Long id, @RequestBody CertificationDto dto) {
        try {
            CertificationDto response = certificationService.update(id, dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("update certification error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable Long id) {
        try {
            certificationService.deleteById(id);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("delete certification error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/from-formation")
    public ResponseEntity<Object> createFromFormation(@RequestBody CertificationFromFormationDto dto) {
        try {
            CertificationDto response = certificationService.createFromFormation(dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            LOGGER.error("createFromFormation certification error", e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
