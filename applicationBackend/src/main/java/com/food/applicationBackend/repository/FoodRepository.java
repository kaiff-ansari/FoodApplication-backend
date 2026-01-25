package com.food.applicationBackend.repository;

import com.food.applicationBackend.models.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<Food,Long> {

    boolean existsByFoodNameIgnoreCaseAndCategoryCategoryId(String foodName, Long categoryId);



}
