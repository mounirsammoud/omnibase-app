package fr.omnilog.omnibase_api.event.controller;

import fr.omnilog.omnibase_api.event.dto.EventDto;
import fr.omnilog.omnibase_api.event.service.EventService;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/events")
public class EventController {
    private static final Logger LOGGER = LogManager.getLogger(EventController.class);
    private final EventService eventService ;

    @GetMapping("/{userId}")
    public  ResponseEntity<Object> findAllByUserId(@PathVariable(value = "userId") Long userId) {
            List<EventDto> response = this.eventService.findAllByUserId(userId);
            if (response == null) {
                return new ResponseEntity<>("Liste vide", HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<Object>  create(@RequestBody EventDto eventDto) {
            EventDto response = eventService.create(eventDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
           return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateById(@PathVariable Long id, @RequestBody EventDto eventDto) {
            eventDto.setId(id);
            EventDto response = eventService.update(eventDto);
            if (response == null) {
                return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteById(@PathVariable(value = "id") Long id) {
            eventService.deleteById(id);
            return new ResponseEntity<>(null, HttpStatus.OK);
    }
}
