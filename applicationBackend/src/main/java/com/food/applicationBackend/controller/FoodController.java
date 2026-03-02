package com.food.applicationBackend.controller;

import com.food.applicationBackend.models.Food;
import com.food.applicationBackend.payload.FoodDTO;
import com.food.applicationBackend.payload.FoodResponse;
import com.food.applicationBackend.service.AppConstants;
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
    public ResponseEntity<FoodDTO> addProduct(@Valid @RequestBody FoodDTO foodDTO,
                                           @PathVariable Long categoryId){

        FoodDTO savedFood = foodService.addProduct(categoryId,foodDTO);
        return new ResponseEntity<>(savedFood, HttpStatus.CREATED);


    }

   @GetMapping("/public/foods")
    public ResponseEntity<FoodResponse> getAllFood(
           @RequestParam(name = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER, required = false)Integer pageNumber,
           @RequestParam(name = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false)Integer pageSize,
           @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_FOODS_BY, required = false) String sortBy,
           @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder){

        FoodResponse getFood = foodService.getAllProducts(pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(getFood, HttpStatus.OK);
    }

   @GetMapping("/public/foods/keyword/{keyword}")
    public ResponseEntity<FoodResponse> getFoodsByKeyword(@PathVariable String keyword,
                                                         @RequestParam(name = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER, required = false)Integer pageNumber,
                                                         @RequestParam(name = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false)Integer pageSize,
                                                         @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_FOODS_BY, required = false) String sortBy,
                                                          @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder){



        FoodResponse foodResponse = foodService.searchFoodByKeyword(keyword,pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(foodResponse,HttpStatus.OK);

    }

    @GetMapping("/public/categories/{categoryId}/foods")
    public ResponseEntity<FoodResponse> getFoodByCategory(@PathVariable Long categoryId,
                                                          @RequestParam(name = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER, required = false)Integer pageNumber,
                                                          @RequestParam(name = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false)Integer pageSize,
                                                          @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_FOODS_BY, required = false) String sortBy,
                                                          @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR,required = false) String sortOrder ){


        FoodResponse foodResponse = foodService.searchByCategory(categoryId,pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(foodResponse,HttpStatus.OK);



    }


    @DeleteMapping("/admin/foods/{foodId}")
    public ResponseEntity<FoodDTO> removeFood(@PathVariable Long foodId){

        FoodDTO deleteFood = foodService.deleteFood(foodId);
        return new ResponseEntity<>(deleteFood,HttpStatus.OK);

    }

    @PutMapping("/admin/foods/{foodId}")
    public ResponseEntity<FoodDTO> updateFood(@PathVariable Long foodId,
                                        @Valid @RequestBody FoodDTO foodDTO){

       FoodDTO updatedFood =  foodService.updateFoodById(foodId, foodDTO);
       return new ResponseEntity<>(updatedFood, HttpStatus.OK);
    }

    @PutMapping("/food/{foodId}/image")
    public ResponseEntity<FoodDTO> updateFoodImage(@PathVariable Long foodId,
                                                         @RequestParam("image") MultipartFile image) throws IOException {


        FoodDTO updatedFood = foodService.updateProductImage(foodId,image);
        return new ResponseEntity<>(updatedFood,HttpStatus.OK);
    }


}
