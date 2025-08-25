package com.saloon.Saloonmicroservice.repository;


import com.saloon.Saloonmicroservice.model.Saloon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface SaloonRepository extends JpaRepository<Saloon,Long> {

    Saloon findByOwnerId(Long id);

    @Query("SELECT s FROM Saloon s WHERE " +
            "LOWER(s.city) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.address) LIKE LOWER(CONCAT('%', :keyword, '%'))")

    List<Saloon> searchSaloons(@Param("keyword") String keyword);


}

