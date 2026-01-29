package ostara2.api.kiosk.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public Map<String, String> handle(ApiException ex) {
        return Map.of("error", ex.getMessage());
    }
}
