package com.saloon.CategoryMicroservice.service;

import com.saloon.CategoryMicroservice.dto.SaloonDTO;
import com.saloon.CategoryMicroservice.model.Category;

import java.util.Set;

public interface CategoryService {

    Category saveCategory(Category category, SaloonDTO saloonDTO);
    Set<Category> getAllCategoriesBySaloon(Long id);
    Category getCategoryById(Long id);
    void deleteCategoryById(Long id,Long saloonId);
    Category findByIdAndSaloonId(Long id, Long saloonId) throws Exception;

}
