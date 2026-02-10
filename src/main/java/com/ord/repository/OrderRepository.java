package com.ord.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ord.entity.Order;
import com.ord.util.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

	// Custom query to update status if needed 
	@Modifying 
	@Query("UPDATE Order o SET o.status = :status, o.updatedAt = :updatedAt WHERE o.orderId = :orderId") 
	void updateStatus(@Param("orderId") String orderId, 
			@Param("status") OrderStatus status, 
			@Param("updatedAt") LocalDateTime updatedAt);
}
