package com.likhith.orderservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.likhith.orderservice.dto.OrderRequest;
import com.likhith.orderservice.model.OrderEntity;
import com.likhith.orderservice.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;

	@Override
	public OrderEntity createOrder(OrderRequest request) {

		log.info("Creating new order for item: {}", request.getItemName());

		OrderEntity entity = new OrderEntity();
		entity.setItemName(request.getItemName());
		entity.setItemPrice(request.getItemPrice());

		OrderEntity savedOrder = orderRepository.save(entity);

		log.info("Order created successfully with ID: {}", savedOrder.getId());

		return savedOrder;
	}

	@Override
	public List<OrderEntity> getAllOrders() {

		log.info("Fetching all orders");

		List<OrderEntity> orders = orderRepository.findAll();

		log.info("Total orders fetched: {}", orders.size());

		return orders;
	}

	@Override
	public OrderEntity findById(Long id) {

		log.info("Fetching order with ID: {}", id);

		return orderRepository.findById(id).orElseThrow(() -> {
			log.error("Order not found with ID: {}", id);
			return new RuntimeException("Order not found with ID: " + id);
		});
	}
}
