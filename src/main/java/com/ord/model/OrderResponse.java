package com.ord.model;

import java.util.List;

import com.ord.util.OrderStatus;

import lombok.Data;
@Data
public class OrderResponse {

	private String orderId; 
	
	private String customerId; 
	
	private OrderStatus status; 
	
	private List<OrderItemResponse> items;
}
