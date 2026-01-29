package ostara2.api.kiosk.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

import ostara2.api.kiosk.model.Client;
import ostara2.api.kiosk.model.Event;
import ostara2.api.kiosk.model.EventType;
import ostara2.api.kiosk.model.Person;
import ostara2.api.kiosk.repository.EventRepository;
import ostara2.api.kiosk.repository.EventTypeRepository;
import ostara2.api.kiosk.exception.ApiException;
import ostara2.api.kiosk.repository.TokenRepository;
import ostara2.api.kiosk.model.Token;



@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepo;
    private final EventTypeRepository eventTypeRepo;
    private final TokenRepository tokenRepo;

    public void addEvent(Person person, Client client, String eventTypeName, String tokenValue) {

        EventType eventType = eventTypeRepo.findByName(eventTypeName)
                .orElseThrow(() -> new ApiException("Event type not found"));

        Token token = tokenRepo.findByValue(tokenValue)
                .orElseThrow(() -> new ApiException("Token not found"));

        Event event = new Event();
        event.setPerson(person);
        event.setClient(client);
        event.setEventType(eventType);
        event.setToken(token);
        event.setTimestamp(Instant.now());

        eventRepo.save(event);
    }


    public List<String> getEventTypeNames() {
        return eventTypeRepo.findAll()
                .stream()
                .map(EventType::getName)
                .toList();
    }
}
