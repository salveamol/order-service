package com.ord.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ord.entity.Order;
import com.ord.entity.OrderItem;
import com.ord.model.OrderItemResponse;
import com.ord.model.OrderRequest;
import com.ord.model.OrderResponse;
import com.ord.repository.OrderRepository;
import com.ord.service.OrderService;
import com.ord.util.OrderEvent;
import com.ord.util.OrderStatus;

@Service
public class OrderServiceImpl implements OrderService {
	
	private final OrderRepository orderRepository; 
	
	private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
	
	public OrderServiceImpl(OrderRepository orderRepository, KafkaTemplate<String, OrderEvent> kafkaTemplate) { 
		this.orderRepository = orderRepository; this.kafkaTemplate = kafkaTemplate; 
	}
	
	@Override 
	public OrderResponse createOrder(OrderRequest request) { 
		String orderId = UUID.randomUUID().toString(); 
		Order order = new Order(); 
		order.setOrderId(orderId); 
		order.setCustomerId(request.getCustomerId()); 
		order.setStatus(OrderStatus.PENDING); 
		order.setCreatedAt(LocalDateTime.now()); 
		order.setUpdatedAt(LocalDateTime.now()); 
		List<OrderItem> items = request.getItems().stream() 
				.map(itemReq -> { 
					OrderItem item = new OrderItem(); 
					item.setProductId(itemReq.getProductId()); 
					item.setQuantity(itemReq.getQuantity()); 
					item.setOrder(order); 
					
					return item; 
					
				})
				.collect(Collectors.toList()); 
		order.setItems(items); 
		orderRepository.save(order); 
		
		// Publish Kafka event 
		OrderEvent event = new OrderEvent("OrderCreated", orderId, request.getCustomerId(), items, OrderStatus.PENDING); 
		kafkaTemplate.send("order-events", event); 
		
		return mapToResponse(order); 
		
	}
	
	@Override 
	public void updateOrderStatus(String orderId, OrderStatus status) { 
		Order order = orderRepository.findById(orderId) .orElseThrow(() -> new RuntimeException("Order not found")); 
		order.setStatus(status); order.setUpdatedAt(LocalDateTime.now()); 
		orderRepository.save(order); 
		
	}
	
	@Override 
	public OrderResponse getOrderById(String orderId) { 
		Order order = orderRepository.findById(orderId) .orElseThrow(() -> new RuntimeException("Order not found")); 
		
		return mapToResponse(order); 
		
	}
	
	private OrderResponse mapToResponse(Order order) { 
		OrderResponse response = new OrderResponse(); 
		response.setOrderId(order.getOrderId()); 
		response.setCustomerId(order.getCustomerId()); 
		response.setStatus(order.getStatus()); 
		response.setItems(order.getItems().stream() 
				.map(i -> new OrderItemResponse(i.getProductId(), i.getQuantity())) 
				.collect(Collectors.toList())); 
		return response; 
		
	}
	
}
