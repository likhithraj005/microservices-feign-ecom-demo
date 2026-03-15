package com.likhith.orderservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.likhith.orderservice.dto.OrderRequest;
import com.likhith.orderservice.model.OrderEntity;
import com.likhith.orderservice.service.OrderService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderEntity> createOrder(@RequestBody OrderRequest request) {

        log.info("Received request to create order: {}", request);

        OrderEntity createdOrder = orderService.createOrder(request);

        log.info("Order created successfully with ID: {}", createdOrder.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);

    }

    @GetMapping
    public ResponseEntity<List<OrderEntity>> getAllOrders() {

        log.info("Received request to fetch all orders");

        List<OrderEntity> orders = orderService.getAllOrders();

        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderEntity> getOrderById(@PathVariable Long id) {

        log.info("Received request to fetch order with ID: {}", id);

        OrderEntity order = orderService.findById(id);

        return ResponseEntity.ok(order);
    }
}

