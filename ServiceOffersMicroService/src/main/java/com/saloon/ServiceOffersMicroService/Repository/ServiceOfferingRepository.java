package com.saloon.ServiceOffersMicroService.Repository;

import com.saloon.ServiceOffersMicroService.model.ServiceOffers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface ServiceOfferingRepository extends JpaRepository<ServiceOffers,Long>
{
    Set<ServiceOffers> findBySaloonId(Long saloonId);
}
