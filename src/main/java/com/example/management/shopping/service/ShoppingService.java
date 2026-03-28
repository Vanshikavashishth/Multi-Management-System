package com.example.management.shopping.service;

import com.example.management.shopping.entity.Customer;
import com.example.management.shopping.entity.Order;
import com.example.management.shopping.entity.Product;
import com.example.management.shopping.repository.CustomerRepository;
import com.example.management.shopping.repository.OrderRepository;
import com.example.management.shopping.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShoppingService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Order placeOrder(Long customerId, List<Long> productIds) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<Product> productsList = productRepository.findAllById(productIds);
        Set<Product> products = productsList.stream().collect(Collectors.toSet());

        Order order = new Order();
        order.setCustomer(customer);
        order.setProducts(products);
        order.setTotalBill(calculateTotalBill(products));

        return orderRepository.save(order);
    }

    @Transactional
    public Order addProductsToOrder(Long orderId, List<Long> productIds) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        List<Product> newProducts = productRepository.findAllById(productIds);
        order.getProducts().addAll(newProducts);
        order.setTotalBill(calculateTotalBill(order.getProducts()));

        return orderRepository.save(order);
    }

    private Double calculateTotalBill(Set<Product> products) {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public List<Order> fetchOrderHistory(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
