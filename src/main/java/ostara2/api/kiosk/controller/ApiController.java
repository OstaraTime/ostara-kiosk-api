package ostara2.api.kiosk.controller;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ostara2.api.kiosk.service.JwtService;
import ostara2.api.kiosk.service.ApiService;

import java.sql.SQLException;
import java.util.*;

@RestController
@RequestMapping("/api-kiosk")
@RequiredArgsConstructor
public class ApiController {


    private final ApiService apiService;

    @GetMapping
    public String api(@RequestParam String token) {
        return apiService.handle(token);
    }

}
