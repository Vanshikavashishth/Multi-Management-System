package com.example.management.food.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "food_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FoodUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;

    @OneToMany(mappedBy = "user")
    private List<FoodOrder> orders = new ArrayList<>();
}
