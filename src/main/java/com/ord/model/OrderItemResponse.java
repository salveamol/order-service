package com.ord.model;

import lombok.Data;

@Data
public class OrderItemResponse {

	public OrderItemResponse(String productId2, int quantity2) {
		// TODO Auto-generated constructor stub
	}

	private String productId; 
	
	private int quantity;
}
