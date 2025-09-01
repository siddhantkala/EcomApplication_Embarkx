package com.siddhant.ecommerce.Ecom.service;

import com.siddhant.ecommerce.Ecom.model.Category;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    void createCategory(Category category);
    String deleteCategory(@PathVariable Long id);

    Category updateCategory(Category category, Long id);
}
