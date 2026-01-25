package com.food.applicationBackend.controller;

import com.food.applicationBackend.models.Food;
import com.food.applicationBackend.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
public class FoodController {


    @Autowired
    private FoodService foodService;

    @PostMapping("/admin/categories/{categoryId}/food")
    public ResponseEntity<Food> addProduct(@Valid @RequestBody Food food,
                                           @PathVariable Long categoryId){

        Food savedFood = foodService.addProduct(categoryId,food);
        return new ResponseEntity<>(savedFood, HttpStatus.CREATED);


    }

   @GetMapping("/public/foods")
    public ResponseEntity<List<Food>> getAllFood(){

        List<Food> getFood = foodService.getAllProducts();
        return new ResponseEntity<>(getFood, HttpStatus.OK);
    }


    @DeleteMapping("/admin/foods/{foodId}")
    public ResponseEntity<String> removeFood(@PathVariable Long foodId){

        foodService.deleteFood(foodId);
        return new ResponseEntity<>("Food Deleted successful",HttpStatus.OK);

    }

    @PutMapping("/admin/foods/{foodId}")
    public ResponseEntity<?> updateFood(@PathVariable Long foodId,
                                        @Valid @RequestBody Food food){

       Food upatedFood =  foodService.updateFoodById(foodId, food);
       return new ResponseEntity<>(upatedFood, HttpStatus.OK);
    }

    @PutMapping("/food/{foodId}/image")
    public ResponseEntity<Food> updateFoodImage(@PathVariable Long foodId,
                                                         @RequestParam("image") MultipartFile image) throws IOException {


        Food updatedFood = foodService.updateProductImage(foodId,image);
        return new ResponseEntity<>(updatedFood,HttpStatus.OK);
    }


}
