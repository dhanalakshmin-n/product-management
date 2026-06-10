package com.dhana.product_management.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
public class ProductResponseDto {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;
}
