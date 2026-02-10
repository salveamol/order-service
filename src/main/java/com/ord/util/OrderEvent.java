package com.ord.util;

import java.util.List;

import org.springframework.stereotype.Component;

import com.ord.entity.OrderItem;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderEvent {

	private String eventType; 
	
	private String orderId; 
	
	private String customerId; 
	
	private List<OrderItem> items; 
	
	private OrderStatus status;
}
