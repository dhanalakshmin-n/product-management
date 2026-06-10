package com.dhana.product_management.controller;

import com.dhana.product_management.dto.GenericResponse;
import com.dhana.product_management.dto.ProductRequestDto;
import com.dhana.product_management.dto.ProductResponseDto;
import com.dhana.product_management.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(
            ProductService service
    ){
        this.service = service;
    }

    @PostMapping
    public GenericResponse<ProductResponseDto> createProduct(
            @Valid @RequestBody ProductRequestDto dto
    ){
        ProductResponseDto response =
                service.createProduct(dto);
        return GenericResponse
                .<ProductResponseDto> builder()
                .success(true)
                .message("Product created")
                .data(response)
                .build();}

    @GetMapping
    public GenericResponse<List<ProductResponseDto>> getAllProducts(){

        List<ProductResponseDto> response =
                service.getAllProducts();
        return GenericResponse
                .<List<ProductResponseDto>>builder()
                .success(true)
                .message("products fetched")
                .data(response)
                .build();
    }

    @GetMapping("/{id}")
    public GenericResponse<ProductResponseDto> getProductById(
            @PathVariable Long id){

        ProductResponseDto response =
                service.getProductById(id);
        return GenericResponse
                .<ProductResponseDto>builder()
                .success(true)
                .message("product fetched")
                .data(response)
                .build();
    }

    @PutMapping("/{id}")
    public GenericResponse<ProductResponseDto> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDto dto) {

        ProductResponseDto response =
                service.updateProduct(id, dto);

        return GenericResponse
                .<ProductResponseDto>builder()
                .success(true)
                .message("Product updated")
                .data(response)
                .build();

    }

    @DeleteMapping("/{id}")
    public GenericResponse<Object> deleteProduct(
            @PathVariable Long id){

        service.deleteProduct(id);

        return GenericResponse
                .<Object>builder()
                .success(true)
                .message("deleted")
                .data(null)
                .build();

    }
}
