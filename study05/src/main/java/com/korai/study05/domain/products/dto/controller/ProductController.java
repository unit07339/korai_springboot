package com.korai.study05.domain.products.dto.controller;

import com.korai.study05.domain.products.dto.dto.CreateProductReq;
import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.korai.study05.domain.products.dto.service.ProductService;
import lombok.RequiredArgsConstructor;


import java.util.List;

@CrossOrigin
@RequiredArgsConstructor

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;


    @PostMapping
    public ResponseEntity<ApiResponse<?>> create(@RequestBody CreateProductReq createProductReq) {
        return ResponseEntity.ok(ApiResponse.ok(productService.register(createProductReq)));
    }

    @GetMapping
    public ResponseEntity<?> getProducts(@RequestParam int page, @RequestParam int rowCount) {
        if (page < 1 || rowCount < 1) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(ApiResponse.ok(productService.findAll(page, rowCount)));
    }
}
