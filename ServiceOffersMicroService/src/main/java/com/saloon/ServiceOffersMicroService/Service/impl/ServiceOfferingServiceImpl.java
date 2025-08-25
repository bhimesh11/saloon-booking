package com.saloon.ServiceOffersMicroService.Service.impl;

import com.saloon.ServiceOffersMicroService.Repository.ServiceOfferingRepository;
import com.saloon.ServiceOffersMicroService.Service.ServiceOfferingservice;
import com.saloon.ServiceOffersMicroService.dto.CategoryDTO;
import com.saloon.ServiceOffersMicroService.dto.SaloonDTO;
import com.saloon.ServiceOffersMicroService.dto.ServiceDTO;
import com.saloon.ServiceOffersMicroService.model.ServiceOffers;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ServiceOfferingServiceImpl implements ServiceOfferingservice {


    private final ServiceOfferingRepository serviceOfferingRepository;

    public ServiceOfferingServiceImpl(ServiceOfferingRepository serviceOfferingRepository) {
        this.serviceOfferingRepository = serviceOfferingRepository;
    }

    @Override
    public ServiceOffers createServiceOffer(SaloonDTO saloonDTO, ServiceDTO serviceDTO, CategoryDTO categoryDTO) {

        ServiceOffers serviceOffers = new ServiceOffers();
        serviceOffers.setImage(serviceDTO.getImage());
        serviceOffers.setSaloonId(saloonDTO.getId());
        serviceOffers.setName(serviceDTO.getName());
        serviceOffers.setDescription(serviceDTO.getDescription());
        serviceOffers.setCategoryId(categoryDTO.getId());
        serviceOffers.setPrice(serviceDTO.getPrice());
        serviceOffers.setDuration(serviceDTO.getDuration());

        serviceOfferingRepository.save(serviceOffers);

        return serviceOffers;

    }

    @Override
    public ServiceOffers updateServices(Long serviceId, ServiceOffers serviceOffers) {

        ServiceOffers serviceOffers1 = serviceOfferingRepository.findById(serviceId).orElse(null);

        if (serviceOffers1 == null) {

            throw new RuntimeException("Service not exists with id " + serviceId);
        } else {
            serviceOffers.setImage(serviceOffers.getImage());
            serviceOffers.setName(serviceOffers.getName());
            serviceOffers.setDescription(serviceOffers.getDescription());
            serviceOffers.setPrice(serviceOffers.getPrice());
            serviceOffers.setDuration(serviceOffers.getDuration());

            serviceOfferingRepository.save(serviceOffers);
        }
        return serviceOffers1;
    }


    @Override
    public Set<ServiceOffers> getAllServicesBySaloonId(Long saloonId, Long CategoryId) {

        Set<ServiceOffers> serviceOffers = serviceOfferingRepository.findBySaloonId(saloonId);
        if (CategoryId != null) {
            serviceOffers.stream().filter((serviceOffers1) -> serviceOffers1.getCategoryId() != null && serviceOffers1.getCategoryId() == CategoryId).collect(Collectors.toSet());
        }
        return serviceOffers;
    }

    @Override
    public Set<ServiceOffers> getServiceByIds(Set<Long> id) {
        List<ServiceOffers> serviceOffers = serviceOfferingRepository.findAllById(id);
        return new HashSet<>(serviceOffers);
    }

    @Override
    public ServiceOffers getServiceById(Long id) {

        ServiceOffers serviceOffers = serviceOfferingRepository.findById(id).orElse(null);
        if (serviceOffers == null) {
            throw new RuntimeException("Service not exists with id " + id);
        }
        return serviceOffers;
    }
}
