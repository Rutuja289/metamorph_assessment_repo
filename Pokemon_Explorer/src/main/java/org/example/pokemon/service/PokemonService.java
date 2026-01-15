package org.example.pokemon.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PokemonService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

    @Cacheable(value = "pokemon", key = "#name")
    public Object getPokemonByName(String name) {
        String url = BASE_URL + name.toLowerCase();
        return restTemplate.getForObject(url, Object.class);
    }
}
