package com.siddhant.ecommerce.Ecom.service;

import com.siddhant.ecommerce.Ecom.model.Category;
import com.siddhant.ecommerce.Ecom.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{
//    private List<Category> categories = new ArrayList<>();
    private Long nextId = 1L;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
        category.setCategoryId(nextId++);
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long id) {
        Category category= categoryRepository.findAll().stream()
                .filter(c->c.getCategoryId().equals(id))
                .findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found"));
        if(category == null){
            return "Category not found";
        }
        categoryRepository.delete(category);
        return "Category with category id "+id+" deleted successfully";
    }

    @Override
    public Category updateCategory(Category category, Long id) {
        Optional<Category> optionalCategory = categoryRepository.findAll().stream()
                .filter(c->c.getCategoryId().equals(id))
                .findFirst();
        if(optionalCategory.isPresent()){
            Category existingCategory = optionalCategory.get();
            existingCategory.setCategoryName(category.getCategoryName());
            categoryRepository.save(existingCategory);
            return existingCategory;
        }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found");
        }
    }
}
