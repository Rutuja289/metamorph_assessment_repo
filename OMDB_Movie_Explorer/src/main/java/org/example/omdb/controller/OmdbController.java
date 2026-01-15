package org.example.omdb.controller;

import org.example.omdb.service.OmdbService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/omdb")
public class OmdbController {

    private final OmdbService omdbService;

    public OmdbController(OmdbService omdbService) {
        this.omdbService = omdbService;
    }

    @GetMapping("/search")
    public Object searchMovies(@RequestParam String title) {
        return omdbService.searchByTitle(title);
    }

    @GetMapping("/details")
    public Object getMovieDetails(@RequestParam String id) {
        return omdbService.getDetailsById(id);
    }
}
