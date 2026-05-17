package fr.omnilog.omnibase_api.event.service;


import fr.omnilog.omnibase_api.event.dto.EventDto;
import fr.omnilog.omnibase_api.event.dto.EventTypeDto;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class EventServiceTest {
    private final EventService eventService;
    private final EventTypeService eventTypeService;

    private  EventTypeDto eventTypeDto;

    private  EventDto eventDto;

    @Autowired
    public EventServiceTest(EventService eventService, EventTypeService eventTypeService) {
        this.eventService = eventService;
        this.eventTypeService = eventTypeService;
    }

    @BeforeEach
    void onInit() {
        eventTypeDto = new EventTypeDto();
        eventTypeDto.setName("Petanque");
        eventDto = new EventDto();
        eventDto.setName("Petanque test");
        eventDto.setAddress("TEST");
        eventDto.setCreatedAt(DateUtils.parseLocalDateToString(DateUtils.getCurrentDate()));
        eventDto.setDateEvent(LocalDate.now());
        eventDto.setNumberOfParticipant(20);
        eventDto.setIsDeleted(Boolean.FALSE);
    }

    @Test
    public void create() throws Exception {

        EventTypeDto saveEventType =  this.eventTypeService.create(eventTypeDto);
        assertEquals(eventTypeDto.getName(),saveEventType.getName());

        /*  Test de sauvegarde d'un evènement */
        eventDto.setEventTypeId(saveEventType.getId());
        EventDto saveService = this.eventService.create(eventDto);
        assertNotNull(saveService);
        assertEquals(eventDto.getName(),saveService.getName());
    }

}