package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.payload.CategoryDTO;
import com.food.applicationBackend.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {


    public CategoryDTO createCategory(CategoryDTO categoryDTO);

    public CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    CategoryDTO getCategoryById(Long categoryId);

    CategoryDTO deleteCategoryById(Long categoryId);

    CategoryDTO updateCategory(Long categoryId, CategoryDTO categoryDTO);


}
