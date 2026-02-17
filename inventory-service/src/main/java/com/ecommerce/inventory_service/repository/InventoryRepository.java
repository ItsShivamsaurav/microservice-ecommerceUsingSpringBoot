package com.ecommerce.inventory_service.repository;

import com.ecommerce.inventory_service.repository.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Stock, String> {
    Optional<Stock> findByProductId(String productId);

}
