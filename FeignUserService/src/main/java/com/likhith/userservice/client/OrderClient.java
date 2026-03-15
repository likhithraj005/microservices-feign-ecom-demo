package com.likhith.userservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.likhith.userservice.model.OrderEvent;
import com.likhith.userservice.config.TracingFeignConfig;


@FeignClient(name = "FeignOrderService", configuration = TracingFeignConfig.class)
//@FeignClient(name = "FeignOrderService")
public interface OrderClient {
	
	@GetMapping("/orders/{id}")
	OrderEvent findById(@PathVariable Long id);
}
