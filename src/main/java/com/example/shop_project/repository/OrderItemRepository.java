package com.example.shop_project.repository;

import com.example.shop_project.dto.OrderDTO;
import com.example.shop_project.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    @Query("SELECT new com.example.shop_project.dto.OrderDTO(c.name, p.name, oi.quantity) " +
            "FROM OrderItem oi " +
            "JOIN Orders o ON oi.orderId = o.id " +
            "JOIN Customer c ON o.customerId = c.id " +
            "JOIN Product p ON oi.productId = p.id")
    List<OrderDTO> getAllDTO();
}
