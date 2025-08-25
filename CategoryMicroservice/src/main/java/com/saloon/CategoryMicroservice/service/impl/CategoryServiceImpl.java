package com.saloon.CategoryMicroservice.service.impl;

import com.saloon.CategoryMicroservice.dto.SaloonDTO;
import com.saloon.CategoryMicroservice.model.Category;
import com.saloon.CategoryMicroservice.repository.CategoryRepository;
import com.saloon.CategoryMicroservice.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private final CategoryRepository categoryRepository;


    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category saveCategory(Category category, SaloonDTO saloonDTO) {
        Category cat = new Category();
        cat.setId(category.getId());
        cat.setName(category.getName());
        cat.setImage(category.getImage());
        cat.setSaloonId(saloonDTO.getId());
        return categoryRepository.save(cat);
    }

    @Override
    public Set<Category> getAllCategoriesBySaloon(Long id) {
        return categoryRepository.findBySaloonId(id);
    }

    @Override
    public Category getCategoryById(Long id) {
        Category ct = categoryRepository.findById(id).orElse(null);
        if (ct == null) {
            throw new RuntimeException("Category not exists with id " + id);
        }
        return ct;
    }

    @Override
    public void deleteCategoryById(Long id, Long saloonId) {
        Category ct = categoryRepository.findById(id).orElse(null);
        if (ct != null) {
            if (ct.getSaloonId().equals(saloonId)) {
                categoryRepository.deleteById(id);
            } else {
                throw new RuntimeException("Category not exists with id " + id);
            }
        }
    }

    @Override
    public Category findByIdAndSaloonId(Long id, Long saloonId) throws Exception {
        Category category= categoryRepository.findByIdAndSaloonId(id,saloonId);
        if(category==null)
        {
            throw new Exception("Category Not found");
        }
        else {
            return category;
        }
    }
}
