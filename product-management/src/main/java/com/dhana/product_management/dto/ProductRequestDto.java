package com.dhana.product_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Data

public class ProductRequestDto {

    @NotBlank(
            message = "product name is required"
    )
    private String name;

    @NotBlank(
            message = "product description required"
    )
    private String description;

    @NotNull(
          message = "price is required"
    )
    @Positive(
            message = "price cannot be negative"
    )
    private BigDecimal price;
}
