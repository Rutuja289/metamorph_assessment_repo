package org.example.metamorph_assessment.controller;

import org.example.metamorph_assessment.service.AqiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aqi")
public class AqiController {

    private final AqiService aqiService;

    public AqiController(AqiService aqiService) {
        this.aqiService = aqiService;
    }

    @GetMapping
    public ResponseEntity<String> getAqi(@RequestParam String city) {
        if (city == null || city.isBlank()) {
            return ResponseEntity.badRequest().body("City is required");
        }
        return ResponseEntity.ok(aqiService.getAqiByCity(city));
    }
}
