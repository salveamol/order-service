package com.ord.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ord.model.OrderRequest;
import com.ord.model.OrderResponse;
import com.ord.service.OrderService;
import com.ord.util.OrderStatus;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// Create a new order
	@PostMapping
	public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
		OrderResponse response = orderService.createOrder(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);

	}

	// Get order by ID
	@GetMapping("/{orderId}")
	public ResponseEntity<OrderResponse> getOrderById(@PathVariable String orderId) {
		OrderResponse response = orderService.getOrderById(orderId);
		return ResponseEntity.ok(response);

	}

	// Update order status (optional endpoint for admin/testing)
	@PutMapping("/{orderId}/status")
	public ResponseEntity<Void> updateOrderStatus(@PathVariable String orderId, @RequestParam OrderStatus status) {
		orderService.updateOrderStatus(orderId, status);
		return ResponseEntity.noContent().build();

	}

}
