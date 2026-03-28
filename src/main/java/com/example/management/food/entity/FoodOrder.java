package com.example.management.food.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "food_order")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private FoodUser user;

    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;

    private String itemDetails;
    private Double totalBill;
    private String status;
}
