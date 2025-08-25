package com.zosh.payment.service.Service.clients;


import com.zosh.payment.service.payload.dto.ServiceDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Set;
@FeignClient("SERVICEOFFERS-SERVICE")
public interface ServiceOfferingFeignClient {
    @GetMapping("/api/service-offering/list/{ids}")
    public ResponseEntity<Set<ServiceDTO>> getServiceOffersBySaloonId(@PathVariable Set<Long> id);


}
