package com.food.applicationBackend.service;

import com.food.applicationBackend.models.Category;
import com.food.applicationBackend.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public Category createCategory(Category category) {

       Category category1 = categoryRepository.findByCategoryName(category.getCategoryName());

       if (category1 != null){

           throw new RuntimeException("Category is " + category1 + " already exists ");

       }

       return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {

        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Long categoryId) {

       return categoryRepository.findById(categoryId).orElseThrow(
                () -> new RuntimeException("Category is not exists "));
    }

    @Override
    public void deleteCategoryById(Long categoryId) {

       Category category =  categoryRepository.findById(categoryId).orElseThrow(
                ()-> new RuntimeException("category does not exits by category Id"));

        categoryRepository.delete(category);
    }

    @Override
    public Category updateCategory(Long categoryId, Category category) {

        Category category1 =  categoryRepository.findById(categoryId).orElseThrow(
                ()-> new RuntimeException("category does not exits by category Id"));

        category1.setCategoryName(category.getCategoryName());
       return categoryRepository.save(category1);

    }
}
