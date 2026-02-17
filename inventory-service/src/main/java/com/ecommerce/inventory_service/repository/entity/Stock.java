package com.ecommerce.inventory_service.repository.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="stock")
@Data
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String Id;
    private String productId;
    private int available;
    private int reserved;
}


