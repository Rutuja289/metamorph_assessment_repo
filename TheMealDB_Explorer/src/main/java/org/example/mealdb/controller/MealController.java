package org.example.mealdb.controller;

import org.example.mealdb.service.MealService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/meal")
public class MealController {

    private final MealService mealService;

    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    @GetMapping("/search")
    public Map searchMeal(@RequestParam String name) {
        return mealService.searchMealByName(name);
    }

    @GetMapping("/random")
    public Map randomMeal() {
        return mealService.getRandomMeal();
    }
}
