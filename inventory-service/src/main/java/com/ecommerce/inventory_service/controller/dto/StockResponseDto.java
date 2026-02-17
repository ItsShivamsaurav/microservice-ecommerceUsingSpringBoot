package com.ecommerce.inventory_service.controller.dto;

import lombok.Data;

@Data
public class StockResponseDto {
    public String productId;
    public int available;
    public int reserved;
}
