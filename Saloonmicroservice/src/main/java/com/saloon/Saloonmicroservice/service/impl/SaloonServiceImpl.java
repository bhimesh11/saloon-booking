package com.saloon.Saloonmicroservice.service.impl;

import com.saloon.Saloonmicroservice.model.Saloon;
import com.saloon.Saloonmicroservice.payload.SaloonDTO;
import com.saloon.Saloonmicroservice.payload.UserDTO;
import com.saloon.Saloonmicroservice.repository.SaloonRepository;
import com.saloon.Saloonmicroservice.service.SaloonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaloonServiceImpl implements SaloonService {

    @Autowired
private SaloonRepository saloonRepository;

    public SaloonServiceImpl(SaloonRepository saloonRepository) {
        this.saloonRepository = saloonRepository;
    }

    @Override
    public Saloon createSaloon(SaloonDTO saloonDTO, UserDTO userDto) {
        Saloon salon = new Saloon();
        salon.setName(saloonDTO.getName());
        salon.setAddress(saloonDTO.getAddress());
        salon.setEmail(saloonDTO.getEmail());
        salon.setCity(saloonDTO.getCity());
        salon.setImages(saloonDTO.getImages());
        salon.setOwnerId(userDto.getUserId());
        salon.setOpenTime(saloonDTO.getOpenTime());
        salon.setCloseTime(saloonDTO.getCloseTime());
        salon.setPhoneNumber(saloonDTO.getPhoneNumber());
        saloonRepository.save(salon);
        return salon;
    }

    @Override
    public Saloon updateSaloon(SaloonDTO saloonDTO, UserDTO userDTO, Long saloonId) {
       Saloon existingSaloon = saloonRepository.findById(saloonId).orElse(null);
       System.out.println(existingSaloon.toString());
        System.out.println(saloonDTO.getId());
        System.out.println(userDTO.getUserId());
       if(existingSaloon!=null && saloonDTO.getId().equals(userDTO.getUserId()))
       {
           existingSaloon.setName(saloonDTO.getName());
           existingSaloon.setAddress(saloonDTO.getAddress());
           existingSaloon.setEmail(saloonDTO.getEmail());
           existingSaloon.setImages(saloonDTO.getImages());
           existingSaloon.setOpenTime(saloonDTO.getOpenTime());
           existingSaloon.setCloseTime(saloonDTO.getCloseTime());
           existingSaloon.setCity(saloonDTO.getCity());
           existingSaloon.setOwnerId(userDTO.getUserId());
           existingSaloon.setPhoneNumber(saloonDTO.getPhoneNumber());
           saloonRepository.save(existingSaloon);
       }
       else {
           throw new RuntimeException();
       }
       return existingSaloon;
    }

    @Override
    public List<Saloon> getAllSaloon() {
        return saloonRepository.findAll();
    }

    @Override
    public Saloon getSaloonById(Long saloonId) {
        Saloon salon = saloonRepository.findById(saloonId).orElse(null);
       if(salon==null)
       {
           throw new RuntimeException("Saloon Details not found");
       }
       return salon;
    }

    @Override
    public Saloon getSaloonByOwnerId(Long ownerId) {
        Saloon salon =  saloonRepository.findByOwnerId(ownerId);
        System.out.println(salon.toString());
        if(salon==null)
        {
            throw new RuntimeException("Saloon not exists");
        }
        return salon;
    }

    @Override
    public List<Saloon> searchSaloonByvcityName(String city) {
        return saloonRepository.searchSaloons(city);
    }
}
