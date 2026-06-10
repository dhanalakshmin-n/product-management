package com.dhana.product_management.service;

import com.dhana.product_management.dto.ProductRequestDto;
import com.dhana.product_management.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto createProduct(
            ProductRequestDto dto
    );

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto getProductById(Long id);

    ProductResponseDto updateProduct(Long id, ProductRequestDto dto);

    void deleteProduct(Long id);
}
