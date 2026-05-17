package fr.omnilog.omnibase_api.event.controller;
import fr.omnilog.omnibase_api.event.dto.UserEventDto;
import fr.omnilog.omnibase_api.event.service.UserEventService;
import fr.omnilog.omnibase_api.exceptions.custom_exception.ExistingDataException;
import fr.omnilog.omnibase_api.exceptions.custom_exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user-event")
// @CrossOrigin("*")
public class UserEventController {
    private static final Logger LOGGER = LogManager.getLogger(UserEventController.class);
    private final UserEventService userEventService ;

    @GetMapping("/{id}")
    public ResponseEntity<Object> findByEventsById(@PathVariable(value = "id") Long id) {
        try {
            List<UserEventDto> response = this.userEventService.findEventsById(id);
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
            LOGGER.error(" findByEventsById message d'error Exception: "+e);
            return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }


}
