package com.saloon.ServiceOffersMicroService.controller;

import com.saloon.ServiceOffersMicroService.Service.ServiceOfferingservice;
import com.saloon.ServiceOffersMicroService.Service.client.CategoryFeignClient;
import com.saloon.ServiceOffersMicroService.Service.client.SaloonFeignClient;
import com.saloon.ServiceOffersMicroService.dto.CategoryDTO;
import com.saloon.ServiceOffersMicroService.dto.SaloonDTO;
import com.saloon.ServiceOffersMicroService.dto.ServiceDTO;
import com.saloon.ServiceOffersMicroService.model.ServiceOffers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering/salon-owner")
public class SaloonServiceOfferingController {

    private final ServiceOfferingservice serviceOfferingservice;
private final SaloonFeignClient saloonFeignClient;
private final CategoryFeignClient categoryFeignClient;

    public SaloonServiceOfferingController(ServiceOfferingservice serviceOfferingservice, SaloonFeignClient saloonFeignClient, CategoryFeignClient categoryFeignClient) {
        this.serviceOfferingservice = serviceOfferingservice;
        this.saloonFeignClient = saloonFeignClient;
        this.categoryFeignClient = categoryFeignClient;
    }

    @PostMapping()
    public ResponseEntity<ServiceOffers> createServiceOffers(@RequestBody ServiceDTO serviceDTO,
    @RequestHeader("Authorization")String jwt) throws Exception {

        SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsByonwerId(jwt).getBody();

        CategoryDTO categoryDTO =categoryFeignClient.getCategoriesByIdAndSaloon(serviceDTO.getCategoryId(),saloonDTO.getId()).getBody();

   ServiceOffers serviceOffering = serviceOfferingservice.createServiceOffer(saloonDTO,serviceDTO,categoryDTO);
        return new ResponseEntity<>(serviceOffering, HttpStatus.CREATED);
    }

    @PatchMapping("/services/{serviceId}")
    public ResponseEntity<ServiceOffers> UpdateService(@PathVariable Long serviceId,
                                                       @RequestBody ServiceOffers serviceOffers) {

        ServiceOffers serviceOffering = serviceOfferingservice.updateServices(serviceId,serviceOffers);
        return ResponseEntity.ok(serviceOffering);
    }


}
