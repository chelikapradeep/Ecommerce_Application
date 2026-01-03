package com.example.demo.dto;

import java.util.Set;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class OrderCreateDto {

    @NotNull
    private Long userId;

    @NotEmpty
    private Set<OrderItemCreateDto> items;
}
