package com.zosh.payment.service.Service.clients;
import com.zosh.payment.service.payload.dto.CategoryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("CATEGORY-SERVICE")
public interface CategoryFeignClient {


    @GetMapping("/api/categories/saloon-owner/saloon/{saloonId}/category/{id}")
    public ResponseEntity<CategoryDTO> getCategoriesByIdAndSaloon(@PathVariable Long id,
                                                                  @PathVariable Long saloonId);

}
