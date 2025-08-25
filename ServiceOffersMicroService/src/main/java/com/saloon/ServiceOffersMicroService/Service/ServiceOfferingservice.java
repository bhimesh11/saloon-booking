package com.saloon.ServiceOffersMicroService.Service;

import com.saloon.ServiceOffersMicroService.dto.CategoryDTO;
import com.saloon.ServiceOffersMicroService.dto.SaloonDTO;
import com.saloon.ServiceOffersMicroService.dto.ServiceDTO;
import com.saloon.ServiceOffersMicroService.model.ServiceOffers;
import java.util.*;

public interface ServiceOfferingservice {
    ServiceOffers createServiceOffer(SaloonDTO  saloonDTO,
                                     ServiceDTO serviceDTO,
                                     CategoryDTO categoryDTO);
    ServiceOffers updateServices(Long serviceId,ServiceOffers serviceOffers);
    Set<ServiceOffers> getAllServicesBySaloonId(Long saloonId,Long CategoryId);
    Set<ServiceOffers> getServiceByIds(Set<Long>id);
    ServiceOffers getServiceById(Long id);
}
