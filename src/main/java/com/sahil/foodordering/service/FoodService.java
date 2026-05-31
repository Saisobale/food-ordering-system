package com.sahil.foodordering.service;

import org.springframework.stereotype.Service;

@Service
public class FoodService {

    public String getWelcomeMessage() {
        return "food service is working successfully!";
    }
}