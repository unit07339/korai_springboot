package com.korai.study05.domain.products.dto.service;

import com.korai.study05.domain.products.dto.dto.CreateProductReq;
import com.korai.study05.domain.products.dto.entity.Product;
import com.korai.study05.domain.products.dto.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
@RequiredArgsConstructor


public class ProductService {
    private final ProductMapper productMapper;

    public Map<String, Object> register(CreateProductReq request) {
        Product product = request.toProduct();
        productMapper.insert(product);
        return Map.of("productId", product.getProductId(), "productName", product.getProductName());

    }

    public List<Product> findAll(int page, int rowCount) {
        return productMapper.findAll(rowCount, ((long) page - 1) * rowCount);

    }
}
