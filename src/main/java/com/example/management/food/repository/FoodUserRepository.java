package com.example.management.food.repository;

import com.example.management.food.entity.FoodUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodUserRepository extends JpaRepository<FoodUser, Long> {
}
