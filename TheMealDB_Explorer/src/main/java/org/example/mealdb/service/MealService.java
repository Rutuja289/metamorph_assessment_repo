package org.example.mealdb.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Service
public class MealService {

    @Value("${mealdb.api.base-url}")
    private String baseUrl;

    @Value("${mealdb.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "meal", key = "#name")
    public Map searchMealByName(String name) {
        String url = UriComponentsBuilder.fromHttpUrl(baseUrl + "search.php")
                .queryParam("s", name)
                .toUriString();
        return restTemplate.getForObject(url, Map.class);
    }

    @Cacheable(value = "meal", key = "'random'")
    public Map getRandomMeal() {
        String url = UriComponentsBuilder.fromHttpUrl(baseUrl + "random.php").toUriString();
        return restTemplate.getForObject(url, Map.class);
    }
}
