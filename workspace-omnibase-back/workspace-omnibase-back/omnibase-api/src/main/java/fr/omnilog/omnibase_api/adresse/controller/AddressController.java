package fr.omnilog.omnibase_api.adresse.controller;

import fr.omnilog.omnibase_api.adresse.dto.AddressDto;
import fr.omnilog.omnibase_api.adresse.service.AdresseService;
import fr.omnilog.omnibase_api.event.controller.EventController;
import fr.omnilog.omnibase_api.event.service.EventTypeService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private static final Logger LOGGER = LogManager.getLogger(EventController.class);

    private final AdresseService adresseService ;

    @GetMapping()
    public  ResponseEntity<Object> getAddresses() {
        try {
            List<AddressDto> response = this.adresseService.findAll();
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            LOGGER.error(" get message d'error: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
