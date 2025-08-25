package com.saloon.CategoryMicroservice.repository;

import com.saloon.CategoryMicroservice.model.Category;
import org.springframework.boot.autoconfigure.jackson.JacksonProperties;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    Set<Category> findBySaloonId(Long saloonId);

    void deleteById(Long id);

    Category findByIdAndSaloonId(Long id,Long saloonId);
}
