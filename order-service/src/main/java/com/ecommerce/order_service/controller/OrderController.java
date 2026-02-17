package com.ecommerce.order_service.controller;

import com.ecommerce.order_service.controller.dto.CreateOrderRequestDto;
import com.ecommerce.order_service.controller.dto.OrderResponseDto;
import com.ecommerce.order_service.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getOrders(){
        return ResponseEntity.ok(orderService.getOrders());
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody @Valid CreateOrderRequestDto dto){
        return ResponseEntity.ok(orderService.create(dto));
    }

    @PatchMapping("/markpaid/{id}")
    public ResponseEntity<Void> markPaid(@PathVariable String id){
        orderService.markPaid(id);
        return  ResponseEntity.ok().build();
    }
}
