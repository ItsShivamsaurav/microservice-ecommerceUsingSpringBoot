package com.ecommerce.order_service.controller.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReserveRequestDto {
    private String productId;
    private int quantity;
}
