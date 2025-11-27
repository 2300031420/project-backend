package com.example.foodd.controller;

import com.example.foodd.model.Order;
import com.example.foodd.repository.OrderRepository;
import com.example.foodd.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final OrderRepository repository;
    private final UserRepository userRepository;

    public OrderController(OrderRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Order> listOrders(@RequestParam(value = "userId", required = false) Long userId) {
        if (userId != null) {
            return repository.findByUserId(userId);
        }
        return repository.findAll();
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        var user = order.getUserId() == null ? null : userRepository.findById(order.getUserId()).orElse(null);
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid user ID");
        }
        if (!"CUSTOMER".equalsIgnoreCase(user.getRole())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only customers can place orders");
        }
        order.setId(null);
        order.setDelivered(false);
        return repository.save(order);
    }

    @PatchMapping("/{id}/delivered")
    public Order updateDeliveryStatus(@PathVariable Long id, @RequestBody DeliveryStatusPayload payload) {
        Order existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        existing.setDelivered(payload.delivered());
        return repository.save(existing);
    }

    public record DeliveryStatusPayload(boolean delivered) {
    }
}

