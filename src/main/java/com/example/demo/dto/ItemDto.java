package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.Set;

import lombok.Data;

@Data
public class ItemDto {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private String sku;

    private Set<Long> categoryIds;
}
