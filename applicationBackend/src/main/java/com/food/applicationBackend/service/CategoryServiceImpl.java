package com.food.applicationBackend.service;

import com.food.applicationBackend.exception.APIException;
import com.food.applicationBackend.exception.ResourceNotFoundException;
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

           throw new APIException("Category with the name " + category.getCategoryName() + " already exist");

       }

       return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {

        List<Category> categories = categoryRepository.findAll();

        if (categories.isEmpty()){
            throw new APIException("No category created till know ");
        }
        return categories;
    }

    @Override
    public Category getCategoryById(Long categoryId) {

       return categoryRepository.findById(categoryId).orElseThrow(
               ()-> new ResourceNotFoundException("Category", "categoryId",categoryId));

    }

    @Override
    public void deleteCategoryById(Long categoryId) {

       Category category =  categoryRepository.findById(categoryId).orElseThrow(
               ()-> new ResourceNotFoundException("Category", "categoryId",categoryId));

        categoryRepository.delete(category);
    }

    @Override
    public Category updateCategory(Long categoryId, Category category) {

        Category category1 =  categoryRepository.findById(categoryId).orElseThrow(
                ()-> new ResourceNotFoundException("Category", "categoryId",categoryId));

        category1.setCategoryName(category.getCategoryName());
       return categoryRepository.save(category1);

    }
}
