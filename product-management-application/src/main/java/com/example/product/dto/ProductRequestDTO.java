package com.example.product.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;


public record ProductRequestDTO(

        @NotBlank(message = "Name is required")
        String name,

        @NotNull
        @Positive
        BigDecimal price,

        @NotNull
        @Min(0)
        Integer quantity,

        @NotBlank
        String category
) {}