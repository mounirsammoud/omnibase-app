package fr.omnilog.omnibase_api.event.service;

import fr.omnilog.omnibase_api.event.dto.EventTypeDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class EventTypeServiceTest {
    @Autowired
    private final EventTypeService eventTypeService;

    private EventTypeDto eventTypeDto;

    @Autowired
    public EventTypeServiceTest(EventTypeService eventTypeService) {
        this.eventTypeService = eventTypeService;
    }

    @BeforeEach
    void onInit() {
        eventTypeDto = new EventTypeDto();
        eventTypeDto.setName("Petank");
    }

    @Test
    public void create()  {
        EventTypeDto saveEventType = eventTypeService.create(eventTypeDto);
        assertEquals(eventTypeDto.getName(), saveEventType.getName());
    }

}