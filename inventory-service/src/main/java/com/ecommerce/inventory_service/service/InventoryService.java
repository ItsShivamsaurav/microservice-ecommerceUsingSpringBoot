package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.controller.dto.ReserveRequestDto;
import com.ecommerce.inventory_service.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public Boolean reserve(ReserveRequestDto dto){
        var s = inventoryRepository.findByProductId(dto.productId).orElseThrow();

        if(s.getAvailable() < dto.quantity)throw new RuntimeException("Out of Stock");

        s.setAvailable(s.getAvailable() - dto.quantity);
        s.setReserved(s.getReserved() + dto.quantity);

        inventoryRepository.save(s);
        return true;
    }

    public void release(String productId, int quantity){
        var s = inventoryRepository.findByProductId(productId).orElseThrow();

        s.setReserved(s.getReserved() - quantity);
        s.setAvailable(s.getAvailable() + quantity);
        inventoryRepository.save(s);
    }

    // Inside InventoryService.java
    @Transactional
    public void confirm(String productId, int quantity) {
        var s = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        // Deduct from reserved because the sale is now final
        s.setReserved(s.getReserved() - quantity);
        inventoryRepository.save(s);
    }

}
