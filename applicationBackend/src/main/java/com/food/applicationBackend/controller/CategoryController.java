package com.food.applicationBackend.controller;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.payload.CategoryDTO;
import com.food.applicationBackend.payload.CategoryResponse;
import com.food.applicationBackend.service.AppConstants;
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
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO){

        CategoryDTO savedCategoryDto = categoryService.createCategory(categoryDTO);
        return new ResponseEntity<>(savedCategoryDto, HttpStatus.CREATED);


    }

    @GetMapping("/categories")
    public ResponseEntity<CategoryResponse> getAllCategory(
            @RequestParam(name = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_CATEGORIES_BY, required = false) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR, required = false) String sortOrder){

        CategoryResponse categoryResponse = categoryService.getAllCategories(pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
    }

    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long categoryId){

       CategoryDTO category =  categoryService.getCategoryById(categoryId);
       return new ResponseEntity<>(category, HttpStatus.OK);


    }

   @DeleteMapping ("/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryId){

     CategoryDTO deleteCategoryDTO =   categoryService.deleteCategoryById(categoryId);
        return new ResponseEntity<>(deleteCategoryDTO, HttpStatus.OK);
    }

    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<?> updateCategoryById(@PathVariable Long categoryId, @RequestBody CategoryDTO categoryDTO){

      CategoryDTO updateCategory =  categoryService.updateCategory(categoryId,categoryDTO);
      return new ResponseEntity<>(updateCategory,HttpStatus.OK);

    }


}
