package com.likhith.orderservice.service;

import java.util.List;

import com.likhith.orderservice.dto.OrderRequest;
import com.likhith.orderservice.model.OrderEntity;

public interface OrderService {
	
	OrderEntity createOrder(OrderRequest request);
	
	List<OrderEntity> getAllOrders();
	
	OrderEntity findById(Long id);
}
