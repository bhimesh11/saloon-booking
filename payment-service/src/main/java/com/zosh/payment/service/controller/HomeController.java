package com.zosh.payment.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController
{
    @GetMapping("/home")
    public String getResponce()
    {
        return "Hello from payment service";
    }
}
