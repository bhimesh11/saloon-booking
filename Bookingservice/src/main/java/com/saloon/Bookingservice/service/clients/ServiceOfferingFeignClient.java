package com.saloon.Bookingservice.service.clients;

import com.saloon.Bookingservice.dto.ServiceDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.*;
@FeignClient("SERVICEOFFERS-SERVICE")
public interface ServiceOfferingFeignClient {
    @GetMapping("/api/service-offering/list/{ids}")
    public ResponseEntity<Set<ServiceDTO>> getServiceOffersBySaloonId(@PathVariable Set<Long> ids);


}
