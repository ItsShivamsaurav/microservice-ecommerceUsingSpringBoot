package com.ecommerce.product_service.service;

import com.ecommerce.product_service.controller.dto.ProductRequest;
import com.ecommerce.product_service.controller.dto.ProductResponse;
import com.ecommerce.product_service.repository.ProductRepository;
import com.ecommerce.product_service.repository.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;



@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse create(ProductRequest dto){

        ProductEntity p = new ProductEntity();
        p.setName(dto.name);
        p.setPrice(dto.price);
        p.setVendorId(dto.vendorId);

        ProductEntity saved = productRepository.save(p);

        ProductResponse response = new ProductResponse();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setPrice(saved.getPrice());
        return response;
    }

    public List<ProductResponse> all(){
        List<ProductEntity> products = productRepository.findAll();

        List<ProductResponse> productDtoList = products
                .stream()
                .map((product -> new ProductResponse(product.getId(), product.getName(), product.getPrice())))
                .toList();

                return productDtoList;
    }
}
