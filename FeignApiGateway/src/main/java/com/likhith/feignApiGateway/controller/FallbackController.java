package com.likhith.feignApiGateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/users")
    public String userFallback() {
        return "User Service is currently unavailable. Please try again later.";
    }

    @GetMapping("/fallback/orders")
    public String orderFallback() {
        return "Order Service is currently unavailable. Please try again later.";
    }
}
