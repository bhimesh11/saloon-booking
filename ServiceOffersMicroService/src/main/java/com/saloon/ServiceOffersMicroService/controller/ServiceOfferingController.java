package com.saloon.ServiceOffersMicroService.controller;

import com.saloon.ServiceOffersMicroService.Service.ServiceOfferingservice;
import com.saloon.ServiceOffersMicroService.model.ServiceOffers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/service-offering")
public class ServiceOfferingController {
  private ServiceOfferingservice serviceOfferingservice;

    public ServiceOfferingController(ServiceOfferingservice serviceOfferingservice) {
        this.serviceOfferingservice = serviceOfferingservice;
    }

    @GetMapping("/saloon/{saloonId}")
    public ResponseEntity<Set<ServiceOffers>> getServiceOffersBySaloonId(@PathVariable Long saloonId,
                                                                         @RequestParam(required = false) Long categoryId) {
        Set<ServiceOffers> serviceOffering = serviceOfferingservice.
                getAllServicesBySaloonId(saloonId, categoryId);

        return ResponseEntity.ok(serviceOffering);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffers> getServiceOffersBySaloonId(@PathVariable Long id) {
    ServiceOffers serviceOffering = serviceOfferingservice.
            getServiceById(id);
        return ResponseEntity.ok(serviceOffering);
    }
    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffers>> getServiceOffersBySaloonId(@PathVariable Set<Long> ids)
    {
        Set<ServiceOffers> serviceOffering = serviceOfferingservice.
                getServiceByIds(ids);
        return ResponseEntity.ok(serviceOffering);
    }

}
