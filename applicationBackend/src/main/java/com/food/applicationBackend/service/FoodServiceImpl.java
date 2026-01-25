package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.models.Food;
import com.food.applicationBackend.repository.CategoryRepository;
import com.food.applicationBackend.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public Food addProduct(Long categoryId, Food food) {

       Category category = categoryRepository.findById(categoryId).orElseThrow(
                ()-> new RuntimeException("Category does not exists please add category "));


        boolean exists = foodRepository
                .existsByFoodNameIgnoreCaseAndCategoryCategoryId(food.getFoodName(), categoryId);

        if (exists){
            throw new RuntimeException("Food is already exits by " + food + " with this is " + category);
        }

        Food food1 = new Food();
              food1.setFoodName(food.getFoodName());
              food1.setDescription(food.getDescription());
              food1.setImage(food.getImage());
              food1.setPrice(food.getPrice());
              food1.setCategory(category);
              return foodRepository.save(food1);

    }

    @Override
    public List<Food> getAllProducts() {

        return foodRepository.findAll();
    }
}
