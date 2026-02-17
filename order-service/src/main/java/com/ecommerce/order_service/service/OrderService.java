package com.ecommerce.order_service.service;

import com.ecommerce.order_service.controller.dto.CreateOrderRequestDto;
import com.ecommerce.order_service.controller.dto.OrderResponseDto;
import com.ecommerce.order_service.controller.dto.ReserveRequestDto;
import com.ecommerce.order_service.event.OrderPlacedEvent;
import com.ecommerce.order_service.repository.OrderRepository;
import com.ecommerce.order_service.repository.entity.OrderEntity;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
//import org.jspecify.annotations.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestClient restClient;
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;


    public String create(CreateOrderRequestDto dto) {
        // 1. RESERVE: Move from 'available' to 'reserved'
        Boolean isReserved = restClient.patch()
                .uri("http://localhost:8080/api/inventory/reserve")
//                .uri("/api/inventory/reserve")
                .body(new ReserveRequestDto(dto.productId, dto.quantity))
                .retrieve()
                .body(Boolean.class);

        if (Boolean.TRUE.equals(isReserved)) {
            try {
                OrderEntity order = new OrderEntity();
                order.setProductId(dto.getProductId());
                order.setQuantity(dto.getQuantity());
                order.setUserId(dto.getUserId());
                order.setStatus("CONFIRMED"); // Mark as confirmed

                try {
                    orderRepository.save(order);
                    // Wait for Kafka to acknowledge before moving to "Confirm Inventory"
                    kafkaTemplate.send("notificationTopic", new OrderPlacedEvent(order.getProductId())).get();
                    log.info("Notification confirmed by broker");
                } catch (Exception e) {
                    log.error("Failed to process order due to Kafka or DB error", e);
                    releaseStock(dto.getProductId(), dto.getQuantity());
                    throw new RuntimeException("Order failed: " + e.getMessage());
                }
                // 2. CONFIRM: Deduct from 'reserved' pool permanently
                restClient.patch()
                        .uri("http://localhost:8080/api/inventory/confirm")
//                        .uri("/api/inventory/confirm")
                        .body(new ReserveRequestDto(dto.productId, dto.quantity))
                        .retrieve()
                        .toBodilessEntity();

                return "Order confirmed and stock deducted.";

            } catch (Exception e) {
                // 3. ROLLBACK: If DB fails, move from 'reserved' back to 'available'
                releaseStock(dto.getProductId(), dto.getQuantity());
                return "Database error. Stock returned to available pool.";
            }
        }
        return "Stock reservation failed.";
    }

    // Helper method to call the Release endpoint
    private void releaseStock(String productId, int quantity) {
        try {
            // We use PatchMapping as defined in your Inventory Controller earlier
            restClient.patch()
                    .uri("http://localhost:8080/api/inventory/release")
//                    .uri("/api/inventory/release")
                    .body(new ReserveRequestDto(productId, quantity))
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            System.err.println("CRITICAL: Failed to release stock for " + productId);
            // In a real app, you would send this to a "Dead Letter Queue" or Retry service
        }
    }


    public void markPaid(String id){
        var o = orderRepository.findById(id).orElseThrow();
        o.setStatus("PAID");
        orderRepository.save(o);
    }

    public List<OrderResponseDto> getOrders() {
          List<OrderEntity> orders = orderRepository.findAll();
          List<OrderResponseDto> orderResponseDtoList = orders
                  .stream()
                  .map((order)->new OrderResponseDto(order.getProductId(), order.getQuantity(), order.getUserId()))
                  .toList();

        return orderResponseDtoList;
    }
}
