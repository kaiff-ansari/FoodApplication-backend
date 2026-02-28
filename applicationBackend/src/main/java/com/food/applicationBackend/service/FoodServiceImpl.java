package com.food.applicationBackend.service;

import com.food.applicationBackend.exception.APIException;
import com.food.applicationBackend.exception.ResourceNotFoundException;
import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.models.Food;
import com.food.applicationBackend.repository.CategoryRepository;
import com.food.applicationBackend.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private CategoryRepository categoryRepository;

   @Autowired
   private FileService fileService;

    @Value("${project.image}")
    private String path;
    @Override
    public Food addProduct(Long categoryId, Food food) {

       Category category = categoryRepository.findById(categoryId).orElseThrow(
                ()-> new ResourceNotFoundException("Category", "categoryId", categoryId));


        boolean exists = foodRepository
                .existsByFoodNameIgnoreCaseAndCategoryCategoryId(food.getFoodName(), categoryId);

        if (exists){
            throw new APIException("Food is already exits by " + food + " with this is " + category);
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

        List<Food> foodList = foodRepository.findAll();

        if (foodList.isEmpty()){
            throw new APIException(" No food till now");
        }
        return foodRepository.findAll();
    }

    @Override
    public void deleteFood(Long foodId) {

      Food food =  foodRepository.findById(foodId).orElseThrow(
                ()-> new ResourceNotFoundException("Food", "foodId",foodId));

      foodRepository.delete(food);
    }

    @Override
    public Food updateFoodById(Long foodId, Food food) {

        Food food1 =  foodRepository.findById(foodId).orElseThrow(
                ()-> new ResourceNotFoundException("Food", "foodId",foodId));



        food1.setFoodName(food.getFoodName());
        food1.setDescription(food.getDescription());
        food1.setImage(food.getImage());
        food1.setPrice(food.getPrice());
        return foodRepository.save(food1);



    }

    @Override
    public Food updateProductImage(Long foodId, MultipartFile image) throws IOException {

        Food food = foodRepository.findById(foodId).orElseThrow(
                ()-> new ResourceNotFoundException("Food", "foodId",foodId));

        String filename = fileService.uploadImage(path,image);
        food.setImage(filename);
       return foodRepository.save(food);
    }

}
