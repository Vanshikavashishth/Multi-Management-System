package com.example.management.food.service;

import com.example.management.food.entity.FoodOrder;
import com.example.management.food.entity.FoodUser;
import com.example.management.food.entity.Restaurant;
import com.example.management.food.repository.FoodOrderRepository;
import com.example.management.food.repository.FoodUserRepository;
import com.example.management.food.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodService {

    private final FoodUserRepository userRepository;
    private final RestaurantRepository restaurantRepository;
    private final FoodOrderRepository orderRepository;

    @Transactional
    public FoodOrder placeOrder(Long userId, Long restaurantId, String itemDetails, Double price) {
        FoodUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        FoodOrder order = new FoodOrder();
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setItemDetails(itemDetails);
        order.setTotalBill(price);
        order.setStatus("PLACED");

        return orderRepository.save(order);
    }

    public List<FoodOrder> trackOrderHistory(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<FoodOrder> fetchOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public Double calculateTotalBillForOrder(Long orderId) {
        FoodOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return order.getTotalBill();
    }
}
