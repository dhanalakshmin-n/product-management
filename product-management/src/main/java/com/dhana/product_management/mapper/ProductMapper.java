package com.dhana.product_management.mapper;

import com.dhana.product_management.dto.ProductResponseDto;
import com.dhana.product_management.entity.Product;

public class ProductMapper {

    public static ProductResponseDto
    toResponseDto(
            Product product){
        return ProductResponseDto
                .builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }
}
