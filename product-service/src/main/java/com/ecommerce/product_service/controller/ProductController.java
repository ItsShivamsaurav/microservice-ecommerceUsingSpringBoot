package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.controller.dto.ProductRequest;
import com.ecommerce.product_service.controller.dto.ProductResponse;
import com.ecommerce.product_service.service.ProductService;
import jakarta.validation.Valid;
//      <dependency>
//        <groupId>org.springframework.boot</groupId>
//        <artifactId>spring-boot-starter-validation</artifactId>
//        </dependency>
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/product")
    public ResponseEntity<List<ProductResponse>> all(){
        return ResponseEntity.ok(productService.all());
    }

    @PostMapping("/product")
    public ResponseEntity<ProductResponse> create(@RequestBody @Valid ProductRequest productRequestDto){
        return ResponseEntity.ok(productService.create(productRequestDto));
    }

}
