package com.likhith.userservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.likhith.userservice.client.OrderClient;
import com.likhith.userservice.dto.UserRequest;
import com.likhith.userservice.model.OrderEvent;
import com.likhith.userservice.model.UserEntity;
import com.likhith.userservice.service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private OrderClient orderClient;

    @PostMapping
    public ResponseEntity<UserEntity> createUser(@RequestBody UserRequest request) {
        log.info("Received request to create user: {}", request);
        UserEntity user = userService.createUser(request);
        log.info("User created successfully with id: {}", user.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>> findUsers() {
        log.info("Received request to fetch all users");
        List<UserEntity> users = userService.getUsers();
        log.info("Returning {} users", users.size());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")  // Corrected from /${id} to /{id}
    public ResponseEntity<UserEntity> findById(@PathVariable Long id) {
        log.info("Received request to fetch user with id: {}", id);
        UserEntity user = userService.findUserById(id);
        log.info("Returning user: {}", user);
        return ResponseEntity.ok(user);
    }
    
    @GetMapping("/{userid}/orders/{id}")
//    @CircuitBreaker(name = "orderServiceCB", fallbackMethod = "orderFallback")
//    @Retry(name = "retryLogic")
    @Retry(name = "retryLogic", fallbackMethod = "orderFallback")
    @CircuitBreaker(name = "orderServiceCB")
    public ResponseEntity<?> fetchOrderData(@PathVariable Long userid, @PathVariable Long id){
    	log.info("Received request to fetch order {} for user {}", id, userid);
    	
    	OrderEvent orderEvent = orderClient.findById(id);
    	
    	return ResponseEntity.ok(orderEvent);
    }
    
    public ResponseEntity<?> orderFallback(Long userid, Long id, Exception ex){

        log.error("Order service is down. Falling back.", ex);

        OrderEvent fallback = new OrderEvent();
        fallback.setId(id);
        fallback.setItemName("Service Unavailable");
        fallback.setItemPrice(0);

        return ResponseEntity.ok(fallback);
    }
}