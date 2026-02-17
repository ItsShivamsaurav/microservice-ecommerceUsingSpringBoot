package com.ecommerce.inventory_service.controller.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReserveRequestDto {
    public String productId;
    public int quantity;
}
