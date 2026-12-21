package com.korai.study05.domain.products.dto.mapper;

import com.korai.study05.domain.products.dto.entity.Product;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ProductMapper {
    int insert(Product product);
    List<Product> findAll(@Param("limit") int limit, @Param("offset") long offset);
    Product findById(@Param("id") int id);
}