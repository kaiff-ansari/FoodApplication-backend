package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.models.Food;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FoodService {
    Food addProduct(Long categoryId, Food food);


    List<Food> getAllProducts();

    void deleteFood(Long foodId);

    Food updateFoodById(Long foodId, Food food);

    Food updateProductImage(Long foodId, MultipartFile image) throws IOException;
}
