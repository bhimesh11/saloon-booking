package com.saloon.ServiceOffersMicroService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class testController
{

    @GetMapping
    public String getString()
    {
        return "Say Hello from ServiceOffersMicroService";
    }
}
