package com.ord.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.ord.model.OrderRequest;
import com.ord.model.OrderResponse;
import com.ord.util.OrderStatus;

@Component
public interface OrderService {

	OrderResponse createOrder(OrderRequest request); 
	
	void updateOrderStatus(String orderId, OrderStatus status); 
	
	OrderResponse getOrderById(String orderId);
}
