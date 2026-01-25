package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.models.Food;

import java.util.List;

public interface FoodService {
    Food addProduct(Long categoryId, Food food);


    List<Food> getAllProducts();

}
