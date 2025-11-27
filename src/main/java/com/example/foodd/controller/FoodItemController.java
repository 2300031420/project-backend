package com.example.foodd.controller;

import com.example.foodd.model.FoodItem;
import com.example.foodd.repository.FoodItemRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "http://localhost:3000")
public class FoodItemController {

    private final FoodItemRepository repository;

    public FoodItemController(FoodItemRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<FoodItem> listItems() {
        return repository.findAll();
    }

    @PostMapping
    public FoodItem addItem(@RequestBody FoodItem foodItem) {
        return repository.save(foodItem);
    }
}

