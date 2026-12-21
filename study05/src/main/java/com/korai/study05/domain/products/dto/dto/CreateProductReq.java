package com.korai.study05.domain.products.dto.dto;


import com.korai.study05.domain.products.dto.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CreateProductReq {
    private String productName;
    private String quantity;
    private String price;

    public Product toProduct() {
        return new Product(0, productName, quantity, price);
    }
}
