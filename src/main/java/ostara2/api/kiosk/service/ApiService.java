package ostara2.api.kiosk.service;

import java.util.Map;
import ostara2.api.kiosk.model.Client;
import ostara2.api.kiosk.exception.ApiException;
import ostara2.api.kiosk.model.Person;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApiService {

    private final JwtService jwtService;
    private final ClientService clientService;
    private final PersonService personService;
    private final EventService eventService;

    public String handle(String token) {

        var claims = jwtService.parse(token);

        Number clientNum = claims.get("client", Number.class);
        Long clientId = clientNum.longValue();

        String action = claims.get("action", String.class);

        Client client = clientService.getClient(clientId);

        switch (action) {

            case "addEvent" -> {
                Object tokenClaim = claims.get("token");

                if (tokenClaim == null) {
                    throw new ApiException("Token missing");
                }

                String personToken = tokenClaim.toString();


                String eventType = claims.get("eventType", String.class);

                Person person = personService.getByToken(personToken);
                eventService.addEvent(person, client, eventType, personToken);

                return "OK";
            }


            case "getName" -> {
//                 Number tokenNum = claims.get("token", Number.class);
//                 String personToken = String.valueOf(tokenNum);
                Object tokenClaim = claims.get("token");

                if (tokenClaim == null) {
                    throw new ApiException("Token missing");
                }

                String personToken = tokenClaim.toString();


                var person = personService.getByToken(personToken);
                return jwtService.create(Map.of("name", person.getName()));
            }



            case "getEventTypes" -> {
                return jwtService.create(Map.of(
                        "eventTypeNames", eventService.getEventTypeNames()
                ));
            }

            case "ping" -> {
                return jwtService.create(Map.of("status", "pong"));
            }

            default -> throw new ApiException("Illegal action");
        }
    }
}
