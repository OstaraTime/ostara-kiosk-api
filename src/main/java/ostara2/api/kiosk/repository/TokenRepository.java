package ostara2.api.kiosk.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import ostara2.api.kiosk.model.Token;

public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByValue(String value);
}
