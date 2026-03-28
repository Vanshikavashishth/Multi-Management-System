package com.example.management.shopping.controller;

import com.example.management.shopping.entity.Order;
import com.example.management.shopping.service.ShoppingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/shopping")
@RequiredArgsConstructor
public class ShoppingController {
    private final ShoppingService shoppingService;

    @PostMapping("/order")
    public String placeOrder(@RequestParam Long customerId, @RequestParam List<Long> productIds) {
        Order o = shoppingService.placeOrder(customerId, productIds);
        return "Order placed with total bill: $" + o.getTotalBill();
    }

    @PostMapping("/order/{orderId}/addProducts")
    public String addProducts(@PathVariable Long orderId, @RequestParam List<Long> productIds) {
        Order o = shoppingService.addProductsToOrder(orderId, productIds);
        return "Products added. New total bill: $" + o.getTotalBill();
    }

    @GetMapping("/history/{customerId}")
    public List<String> getHistory(@PathVariable Long customerId) {
        return shoppingService.fetchOrderHistory(customerId).stream()
                .map(o -> "OrderID: " + o.getId() + " - Total: $" + o.getTotalBill())
                .collect(Collectors.toList());
    }
}
