package com.saloon.Saloonmicroservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saloon.Saloonmicroservice.model.Saloon;
import com.saloon.Saloonmicroservice.payload.SaloonDTO;
import com.saloon.Saloonmicroservice.payload.UserDTO;
import com.saloon.Saloonmicroservice.service.SaloonService;
import com.saloon.Saloonmicroservice.service.client.UserfeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saloons")
public class SaloonController {


    private final SaloonService saloonService;
    private final UserfeignClient userfeignClient;


    public SaloonController(SaloonService saloonService, UserfeignClient userfeignClient) {
        this.saloonService = saloonService;
        this.userfeignClient = userfeignClient;
    }

    @PostMapping()
    public ResponseEntity<SaloonDTO> createSaloon(@RequestBody SaloonDTO saloonDTO,
                                                  @RequestHeader("Authorization") String jwt) throws Exception {

        UserDTO userDTO = userfeignClient.getUserProfile(jwt).getBody();
        ObjectMapper ob = new ObjectMapper();
       String viewUSerDTo = ob.writerWithDefaultPrettyPrinter().writeValueAsString(userDTO);
        System.out.println(viewUSerDTo);
        Saloon saloon = saloonService.createSaloon(saloonDTO, userDTO);
        SaloonDTO saloonDTO1 = SaloonMapper.mapToDTO(saloon);
        return ResponseEntity.ok(saloonDTO1);
    }

    @PatchMapping("/{saloonId}")
    public ResponseEntity<SaloonDTO> updateSalon(@PathVariable("saloonId") Long saloonId,
                                                 @RequestBody SaloonDTO saloonDTO,
                                                 @RequestHeader("Authorization") String jwt) throws Exception {
        UserDTO userDTO = userfeignClient.getUserProfile(jwt).getBody();
        Saloon saloon = saloonService.updateSaloon(saloonDTO, userDTO, saloonId);
        SaloonDTO saloonDTO1 = SaloonMapper.mapToDTO(saloon);
        return ResponseEntity.ok(saloonDTO1);
    }

    @GetMapping
    public ResponseEntity<List<SaloonDTO>> getSaloonDetails() {
        List<Saloon> saloon = saloonService.getAllSaloon();
        List<SaloonDTO> salonDtoList = saloon.stream().map(SaloonMapper::mapToDTO).toList();
        return ResponseEntity.ok(salonDtoList);
    }

    @GetMapping("/{saloonId}")
    public ResponseEntity<SaloonDTO> getSaloonDetailsById(@PathVariable Long saloonId) {
        Saloon saloon = saloonService.getSaloonById(saloonId);
        SaloonDTO salonDto = SaloonMapper.mapToDTO(saloon);
        return ResponseEntity.ok(salonDto);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SaloonDTO>> getSaloonDetails(@RequestParam("city") String city) {
        List<Saloon> saloon = saloonService.searchSaloonByvcityName(city);
        List<SaloonDTO> salonDtoList = saloon.stream().map(SaloonMapper::mapToDTO).toList();
        return ResponseEntity.ok(salonDtoList);
    }

    @GetMapping("/owner")
    public ResponseEntity<SaloonDTO> getSaloonDetailsByonwerId(
                                                               @RequestHeader("Authorization") String jwt) throws Exception {
        UserDTO userDTO = userfeignClient.getUserProfile(jwt).getBody();
        if (userDTO == null) {
            throw new Exception("User Not found");
        }
        Saloon saloon = saloonService.getSaloonByOwnerId(userDTO.getUserId());
        SaloonDTO salonDto = SaloonMapper.mapToDTO(saloon);
        return ResponseEntity.ok(salonDto);
    }


}
