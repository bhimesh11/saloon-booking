package com.saloon.CategoryMicroservice.controller;

import com.saloon.CategoryMicroservice.dto.SaloonDTO;
import com.saloon.CategoryMicroservice.model.Category;
import com.saloon.CategoryMicroservice.repository.CategoryRepository;
import com.saloon.CategoryMicroservice.service.CategoryService;
import com.saloon.CategoryMicroservice.service.Client.CategoryFeignClient;
import com.saloon.CategoryMicroservice.service.Client.SaloonFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/categories/saloon-owner")
public class SaloonCategoryController {

    @Autowired
    private final CategoryService categoryService;
    @Autowired
    private final SaloonFeignClient SaloonFeignClient;
    @Autowired
    private SaloonFeignClient saloonFeignClient;

    public SaloonCategoryController(CategoryService categoryService, CategoryFeignClient categoryFeignClient, com.saloon.CategoryMicroservice.service.Client.SaloonFeignClient saloonFeignClient) {
        this.categoryService = categoryService;

        SaloonFeignClient = saloonFeignClient;
    }




    @PostMapping()
    public ResponseEntity<Category> createCategory(@RequestBody Category
                                                               category,
                                                   @RequestHeader("Authorization")String jwt) throws Exception {
        SaloonDTO saloonDTO = SaloonFeignClient.getSaloonDetailsByonwerId(jwt).getBody();
        System.out.println(saloonDTO.toString());
        Category cat = new Category();
        cat.setSaloonId(saloonDTO.getId());
        cat = categoryService.saveCategory(category,saloonDTO);
        return ResponseEntity.ok(cat);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable long id,@RequestHeader("Authorization")String jwt) throws Exception {
        SaloonDTO  saloonDTO =saloonFeignClient.getSaloonDetailsByonwerId(jwt).getBody();
        Long sa = saloonDTO.getId();
categoryService.deleteCategoryById(id,sa);
        return ResponseEntity.ok("Category deleted successfully");

    }
    @GetMapping("/saloon/{saloonId}/category/{id}")
    public ResponseEntity<Category> getCategoriesByIdAndSaloon(@PathVariable Long id,
                                                                    @PathVariable Long saloonId) throws Exception {
    Category category= categoryService.findByIdAndSaloonId(id,saloonId);
        return ResponseEntity.ok(category);

    }
}
