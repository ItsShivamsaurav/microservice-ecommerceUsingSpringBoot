package com.ecommerce.order_service.repository;

import com.ecommerce.order_service.repository.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, String> {
}
