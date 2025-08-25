package com.saloon.Saloonmicroservice.service;


import com.saloon.Saloonmicroservice.model.Saloon;
import com.saloon.Saloonmicroservice.payload.SaloonDTO;
import com.saloon.Saloonmicroservice.payload.UserDTO;

import java.util.List;

public interface SaloonService {
    Saloon createSaloon(SaloonDTO saloon, UserDTO userDto);
    Saloon updateSaloon(SaloonDTO saloonDTO, UserDTO userDTO,Long saloonId);
    List<Saloon> getAllSaloon();
    Saloon getSaloonById(Long saloonId);
    Saloon getSaloonByOwnerId(Long ownerId);
    List<Saloon> searchSaloonByvcityName(String city);

}
