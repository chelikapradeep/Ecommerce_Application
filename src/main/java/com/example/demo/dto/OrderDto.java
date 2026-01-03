package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

import com.example.demo.model.OrderStatus;

import lombok.Data;

@Data
public class OrderDto {

    private Long id;

    private Long userId;

    private OrderStatus status;

    private LocalDateTime createdAt;

    private BigDecimal total;

    private Set<OrderItemDto> items;
}
