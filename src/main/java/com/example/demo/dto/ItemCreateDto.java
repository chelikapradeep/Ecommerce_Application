package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.Set;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ItemCreateDto {

    @NotBlank
    private String name;

    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    @Min(0)
    private Integer stock;

    private Set<Long> categoryIds;
}
