package fr.omnilog.omnibase_api.agence.controller;

import fr.omnilog.omnibase_api.agence.dto.AgencyCreateDto;
import fr.omnilog.omnibase_api.agence.dto.GetAgencyDto;
import fr.omnilog.omnibase_api.agence.service.AgencyService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agency")
public class AgencyController {
    private static final Logger LOGGER = LogManager.getLogger(AgencyController.class);
    private final AgencyService agencyService;

    @Autowired
    AgencyController(AgencyService agencyService){
    this.agencyService = agencyService;
    }

    @GetMapping
    public List<GetAgencyDto> findAllAgency() {
            return this.agencyService.findAll();
    }

    @PostMapping()
    public ResponseEntity<Object> create (@RequestBody AgencyCreateDto agencyCreateDto){
        GetAgencyDto response = agencyService.create(agencyCreateDto);
        if (response == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable(value = "id") Long id, @RequestBody AgencyCreateDto agencyCreateDto) {
            GetAgencyDto response = agencyService.update(agencyCreateDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable(value = "id") Long id) {
        agencyService.deleteById(id);
        return new ResponseEntity<>(null, HttpStatus.OK);
    }

}

