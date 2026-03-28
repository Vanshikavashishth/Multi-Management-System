package com.example.management.food.controller;

import com.example.management.food.entity.FoodOrder;
import com.example.management.food.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/food")
@RequiredArgsConstructor
public class FoodController {
    private final FoodService foodService;

    @PostMapping("/order")
    public String placeOrder(@RequestParam Long userId, @RequestParam Long restaurantId,
            @RequestParam String itemDetails, @RequestParam Double price) {
        FoodOrder o = foodService.placeOrder(userId, restaurantId, itemDetails, price);
        return "Food Order Placed: " + o.getItemDetails();
    }

    @GetMapping("/history/{userId}")
    public List<String> history(@PathVariable Long userId) {
        return foodService.trackOrderHistory(userId).stream()
                .map(o -> o.getItemDetails() + " - " + o.getStatus())
                .collect(Collectors.toList());
    }
}
