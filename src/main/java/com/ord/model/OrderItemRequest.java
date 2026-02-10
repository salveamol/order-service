package com.ord.model;

import lombok.Data;

@Data
public class OrderItemRequest {

	private String productId; 
	
	private int quantity;
}
