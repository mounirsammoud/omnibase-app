package fr.omnilog.omnibase_api.user.controller;

import fr.omnilog.omnibase_api.user.dto.CreateUpdateDirectionDto;
import fr.omnilog.omnibase_api.user.dto.GetDirectionDto;
import fr.omnilog.omnibase_api.user.dto.UserDto;
import fr.omnilog.omnibase_api.user.service.DirectionService;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/direction")
public class DirectionController {

    private DirectionService directionService;

    public DirectionController(DirectionService directionService) {
        this.directionService = directionService;
    }

    private static final Logger LOGGER = LogManager.getLogger(DirectionController.class);

    @GetMapping("/functions-without-consultants/{functions}")
    @ResponseBody
    public List<GetDirectionDto> getDirectionsByName(@PathVariable(value = "functions") List<String> functions) {
        try {
            return this.directionService.findAllDirections(functions);
        } catch (Exception e) {
            LOGGER.error("get employees", e);
        }
        return null;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findOneDirection(@PathVariable(value = "id") Long id) {
        try {
            GetDirectionDto response = this.directionService.findOneDirection(id);
            if (response == null) {
                return new ResponseEntity<>("Liste vide", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("list  message d'error: " + e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping()
    public ResponseEntity<Object> create(@RequestBody CreateUpdateDirectionDto dto) {
        try {
            GetDirectionDto response = directionService.create(dto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error(" create message d'error Exception: " + e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateById(@PathVariable Long id, @RequestBody CreateUpdateDirectionDto dto) {
        try {
            GetDirectionDto response = directionService.update(id, dto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error(" update message d'error Exception: " + e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable(value = "id") Long id) {
        try {
            directionService.deleteById(id);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            LOGGER.error(" deleteById message d'error NotFoundException: " + e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            LOGGER.error(" deleteById message d'error ExistingDataException: " + e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error(" deleteById message d'error Exception: " + e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
