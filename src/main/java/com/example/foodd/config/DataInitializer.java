package com.example.foodd.config;

import com.example.foodd.model.FoodItem;
import com.example.foodd.model.User;
import com.example.foodd.repository.FoodItemRepository;
import com.example.foodd.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(FoodItemRepository foodItemRepository, UserRepository userRepository) {
        return args -> {
            if (foodItemRepository.count() == 0) {
                foodItemRepository.save(new FoodItem(null, "Margherita Pizza", 10.0));
                foodItemRepository.save(new FoodItem(null, "Veggie Burger", 8.5));
                foodItemRepository.save(new FoodItem(null, "Pasta Alfredo", 9.25));
            }

            if (userRepository.count() == 0) {
                userRepository.save(new User(null, "Alex Singh", "CUSTOMER"));
                userRepository.save(new User(null, "Priya Patel", "CUSTOMER"));
                userRepository.save(new User(null, "Marcus Lee", "MANAGER"));
            }
        };
    }
}

