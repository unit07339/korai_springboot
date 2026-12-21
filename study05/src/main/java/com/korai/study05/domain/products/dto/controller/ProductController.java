package com.korai.study05.domain.products.dto.controller;

import com.korai.study05.domain.products.dto.dto.CreateProductReq;
import com.korai.study05.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @PostMapping
    public ResponseEntity<ApiResponse<?>> create(@RequestBody CreateProductReq createProductReq) {
        System.out.println(createProductReq);
        return ResponseEntity.ok(ApiResponse.ok());
    }

    @GetMapping
    public ResponseEntity<?> getProducts(@RequestParam int page, @RequestParam int rowCount) {
        System.out.println("페: " + page);
        System.out.println("row: " + rowCount);
        return ResponseEntity.ok(ApiResponse.ok(List.of()));
    }
}
