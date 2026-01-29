package ostara2.api.kiosk.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ostara2.api.kiosk.model.Person;
import ostara2.api.kiosk.repository.PersonRepository;
import ostara2.api.kiosk.exception.ApiException;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository repo;

    public Person getByToken(String token) {
        return repo.findByToken(token)
                .orElseThrow(() -> new ApiException("Person not found"));
    }
}
