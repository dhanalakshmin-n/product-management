package com.dhana.product_management.service;

import com.dhana.product_management.dto.ProductRequestDto;
import com.dhana.product_management.dto.ProductResponseDto;
import com.dhana.product_management.entity.Product;
import com.dhana.product_management.exception.ResourceNotfoundException;
import com.dhana.product_management.mapper.ProductMapper;
import com.dhana.product_management.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl
        implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository){
        this.repository = repository;
    }
    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Product product =
                Product.builder()
                        .name(dto.getName())
                        .description((dto.getDescription()))
                        .price(dto.getPrice())
                        .build();

        Product saved = repository.save(product);
        return ProductMapper
                .toResponseDto(product);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<Product> products = repository.findAll();

        return products.stream()
                .map(ProductMapper::toResponseDto)
                .toList();
    }

    @Override
    public ProductResponseDto getProductById(Long id) {

        Product product =
                repository.findById(id)
                        .orElseThrow(
                                ()-> new ResourceNotfoundException(
                                        "Product not found"));
        return ProductMapper
                .toResponseDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {

        Product product =
                repository.findById(id)
                        .orElseThrow(
                                ()-> new ResourceNotfoundException(
                                        "Product id not found"));

        product.setName(dto.getName());
        product.setDescription((dto.getDescription()));
        product.setPrice(dto.getPrice());

        Product updated = repository.save(product);

        return ProductMapper
                .toResponseDto(product);
    }

    @Override
    public void deleteProduct(Long id) {

        Product product =
                repository.findById(id)
                        .orElseThrow(
                                ()-> new ResourceNotfoundException(
                                        "Product not found to delete"));

        repository.delete(product);
    }


}
