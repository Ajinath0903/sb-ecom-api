package com.ecommerce.sb.project.Service;

import com.ecommerce.sb.project.Model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> getAllCategories();

    //Optional<Category> getCategoryById(Long categoryId);

    Category createCategory(Category category);

    String deleteCategory(long categoryId);

    Category updateCategory(Category category, Long categoryId);

    Category getCategoryById(Long categoryId);
}
