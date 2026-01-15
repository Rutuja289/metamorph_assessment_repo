package org.example.pokemon.controller;

import org.example.pokemon.service.PokemonService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/search")
    public Object searchPokemon(@RequestParam String name) {
        return pokemonService.getPokemonByName(name);
    }
}
