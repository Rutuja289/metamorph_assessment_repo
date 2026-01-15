package org.example.weather.controller;

import org.example.weather.service.WeatherService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public Map getWeather(@RequestParam String city) {
        return weatherService.getWeatherByCity(city);
    }
}
