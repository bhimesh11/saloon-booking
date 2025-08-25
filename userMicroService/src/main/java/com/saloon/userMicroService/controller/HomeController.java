package com.saloon.userMicroService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/home")
    public String homeControllerHandler()
    {
        return "User Microservice for saloon booking system";
    }
}
