package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.controller.dto.ReserveRequestDto;
import com.ecommerce.inventory_service.repository.InventoryRepository;
import com.ecommerce.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PatchMapping("/reserve")
    public ResponseEntity<Boolean> reserve(@RequestBody ReserveRequestDto dto){

        return ResponseEntity.ok(inventoryService.reserve(dto));
    }

    @PatchMapping("/release")
    public ResponseEntity<Void> release(@RequestBody ReserveRequestDto dto){
        inventoryService.release(dto.productId, dto.quantity);
        return ResponseEntity.ok().build();
    }


    @PatchMapping("/confirm")
    public ResponseEntity<Void> confirm (@RequestBody ReserveRequestDto dto){
        inventoryService.confirm(dto.productId, dto.quantity);
        return ResponseEntity.ok().build();
    }


}
