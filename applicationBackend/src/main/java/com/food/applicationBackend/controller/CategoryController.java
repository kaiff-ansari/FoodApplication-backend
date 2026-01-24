package com.food.applicationBackend.controller;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(("/api"))
public class CategoryController {
    @Autowired
    private CategoryService categoryService;


    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category){

        Category category1 = categoryService.createCategory(category);
        return new ResponseEntity<>(category1, HttpStatus.CREATED);


    }

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategory(){

        List<Category> allCategories = categoryService.getAllCategories();
        return new ResponseEntity<>(allCategories, HttpStatus.OK);
    }

    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long categoryId){

       Category category =  categoryService.getCategoryById(categoryId);
       return new ResponseEntity<>(category, HttpStatus.OK);


    }

   @DeleteMapping ("/categories/{categoryId}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long categoryId){

        categoryService.deleteCategoryById(categoryId);
        return new ResponseEntity<>("Deleted successfully ", HttpStatus.OK);
    }

    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<?> updateCategoryById(@PathVariable Long categoryId, @RequestBody Category category){

      Category updateCategory =  categoryService.updateCategory(categoryId,category);
      return new ResponseEntity<>(updateCategory,HttpStatus.OK);

    }


}
