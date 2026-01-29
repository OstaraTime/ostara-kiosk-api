package ostara2.api.kiosk.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ostara2.api.kiosk.model.Client;
import ostara2.api.kiosk.repository.ClientRepository;
import ostara2.api.kiosk.exception.ApiException;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository repo;

    public Client getClient(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException("Client not found"));
    }
}




/*

package ostara2.api.kiosk.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository repo;

    public Client getClient(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ApiException("Client not found"));
    }
}
*/
