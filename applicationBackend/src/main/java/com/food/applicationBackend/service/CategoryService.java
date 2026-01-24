package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;

import java.util.List;

public interface CategoryService {


    public Category createCategory(Category category);

    public List<Category> getAllCategories();

    Category getCategoryById(Long categoryId);

    void deleteCategoryById(Long categoryId);

    Category updateCategory(Long categoryId, Category category);
}
