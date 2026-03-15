package com.likhith.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class FeignUserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FeignUserServiceApplication.class, args);
	}
	
	//Auth / User Service → handles login, register, password encryption, JWT generation
	
	//API Gateway        → validates JWT for every request, JWT validation in API Gateway - This ensures all services are protected.
	//Role-based auth    — enforce at the API Gateway only
	//Other Services     → trust gateway (orders, payments, etc.)
	
	//Register user
	//Login user
	//Encrypt password
	//Generate JWT
	//Store role

}
