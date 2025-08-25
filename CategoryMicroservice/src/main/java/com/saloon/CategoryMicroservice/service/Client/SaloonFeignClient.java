package com.saloon.CategoryMicroservice.service.Client;

import com.saloon.CategoryMicroservice.dto.SaloonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient("SALOON-SERVICE")
public interface SaloonFeignClient {
    @GetMapping("/api/saloons/owner")
    public ResponseEntity<SaloonDTO> getSaloonDetailsByonwerId(
                                                               @RequestHeader("Authorization") String jwt) throws Exception;


    @GetMapping("/api/saloons/{salonId}")
    public ResponseEntity<SaloonDTO> getSalonById(@PathVariable Long salonId)
            throws Exception;
}
