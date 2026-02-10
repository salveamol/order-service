package com.ord.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ord.util.OrderStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Table(name = "orders")
@Data
public class Order {
	
	@Id private String orderId; 
	
	private String customerId; 
	
	@Enumerated(EnumType.STRING) 
	private OrderStatus status; 
	
	private LocalDateTime createdAt; 
	
	private LocalDateTime updatedAt; 
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY) 
	private List<OrderItem> items = new ArrayList<>();
}
