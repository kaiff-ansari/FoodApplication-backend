package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.models.Food;
import com.food.applicationBackend.payload.FoodDTO;
import com.food.applicationBackend.payload.FoodResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface FoodService {
    FoodDTO addProduct(Long categoryId, FoodDTO foodDTO);


    FoodResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    FoodResponse searchFoodByKeyword(String keyword,Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    FoodResponse searchByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    FoodDTO deleteFood(Long foodId);

    FoodDTO updateFoodById(Long foodId, FoodDTO foodDTO);

    FoodDTO updateProductImage(Long foodId, MultipartFile image) throws IOException;
}
