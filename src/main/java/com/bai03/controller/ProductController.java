package com.bai03.controller;

import com.bai03.dto.ProductRequest;
import com.bai03.entity.Product;
import com.bai03.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository repository;

    @PostMapping
    public Product create(
            @Valid @RequestBody ProductRequest request
    ) {

        Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();

        return repository.save(product);
    }
}

