package fr.omnilog.omnibase_api.user.controller;

import fr.omnilog.omnibase_api.event.dto.EventDto;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import fr.omnilog.omnibase_api.user.dto.SkillDto;
import fr.omnilog.omnibase_api.user.mapper.UserMapper;
import fr.omnilog.omnibase_api.user.service.SkillService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/skills")
public class SkillController {
    private static final Logger LOGGER = LogManager.getLogger(SkillController.class);
    @Autowired
    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @GetMapping
    public List<SkillDto> findAllSkill() {
        try {
            return this.skillService.findAll();
        } catch (Exception e) {
            LOGGER.error("get skills", e);
        }
        return null;
    }


    @PostMapping()
    public ResponseEntity<Object> create(@RequestBody SkillDto eventDto) {
        try {
            SkillDto response = skillService.create(eventDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            LOGGER.error(" create message d'error NotFoundException: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            LOGGER.error(" create message d'error ExistingDataException: "+e);
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" create message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable(value = "id") Long id, @RequestBody SkillDto eventDto) {
        try {
            eventDto.setId(id);
            SkillDto response = skillService.update(eventDto);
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
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" update message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable(value = "id") Long id) {
        try {
            skillService.deleteById(id);
            return new ResponseEntity<>(null, HttpStatus.OK);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (ExistingDataException e) {
            e.printStackTrace();
            return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
        }catch (Exception e){
            e.printStackTrace();
            LOGGER.error(" update message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
