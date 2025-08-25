package com.saloon.Saloonmicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SaloonmicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaloonmicroserviceApplication.class, args);
	}

}
