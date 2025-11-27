package com.example.foodd.config;

import com.example.foodd.model.FoodItem;
import com.example.foodd.repository.FoodItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedFoodItems(FoodItemRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new FoodItem(null, "Margherita Pizza", 10.0));
                repository.save(new FoodItem(null, "Veggie Burger", 8.5));
                repository.save(new FoodItem(null, "Pasta Alfredo", 9.25));
            }
        };
    }
}

