package com.ecommerce.product_service.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;

@Data
public class ProductRequest {
    @NotBlank
    public String name;
    @Positive
    public double price;
    @NotBlank
    public String vendorId;

}
