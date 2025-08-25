package com.saloon.CategoryMicroservice.controller;

import com.saloon.CategoryMicroservice.model.Category;
import com.saloon.CategoryMicroservice.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/by-saloon/{id}")
    public ResponseEntity<Set<Category>> getCategoriesBySaloon(@PathVariable Long id)
    {
        Set<Category> categories = categoryService.getAllCategoriesBySaloon(id);
        return ResponseEntity.ok(categories);

    }
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoriesById(@PathVariable Long id)
    {
   Category categories = categoryService.getCategoryById(id);
        return ResponseEntity.ok(categories);
    }

}

