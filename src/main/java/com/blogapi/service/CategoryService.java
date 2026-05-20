package com.blogapi.service;

import com.blogapi.model.entity.Category;
import com.blogapi.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(
            CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(
            Category category) {

        return categoryRepository.save(
                category);
    }

    public List<Category> getAllCategories() {

        return categoryRepository.findAll();
    }
}