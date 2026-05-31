package com.sahil.foodordering.controller;

import com.sahil.foodordering.service.FoodService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    private final FoodService foodService;

    public HomeController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to Food Ordering System";
    }

    @GetMapping("/hello")
    public String hello() {
        return foodService.getWelcomeMessage();
    }
}