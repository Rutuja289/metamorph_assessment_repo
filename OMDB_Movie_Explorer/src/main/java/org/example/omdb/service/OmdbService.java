package org.example.omdb.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class OmdbService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${omdb.api.key}")
    private String apiKey;

    private static final String BASE_URL = "https://www.omdbapi.com/";

    @Cacheable(value = "movies", key = "#title")
    public Object searchByTitle(String title) {
        String url = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("apikey", apiKey)
                .queryParam("s", title)
                .toUriString();
        return restTemplate.getForObject(url, Object.class);
    }

    @Cacheable(value = "movies", key = "#id")
    public Object getDetailsById(String id) {
        String url = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("apikey", apiKey)
                .queryParam("i", id)
                .toUriString();
        return restTemplate.getForObject(url, Object.class);
    }
}
