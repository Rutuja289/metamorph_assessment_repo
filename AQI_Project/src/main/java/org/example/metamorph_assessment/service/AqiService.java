package org.example.metamorph_assessment.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AqiService {

    @Value("${aqi.api.token}")
    private String token;

    private static final String URL =
            "https://api.waqi.info/feed/{city}/?token={token}";

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "aqiCache", key = "#city")
    public String getAqiByCity(String city) {
        return restTemplate.getForObject(
                URL,
                String.class,
                city,
                token
        );
    }
}
