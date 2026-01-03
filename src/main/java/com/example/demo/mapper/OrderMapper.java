package com.example.demo.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.OrderItemDto;
import com.example.demo.model.OrderEntity;
import com.example.demo.model.OrderItem;

@Component
public class OrderMapper {

    public OrderDto toDto(OrderEntity order) {
        OrderDto dto = new OrderDto();

        dto.setId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setStatus(order.getStatus());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setTotal(order.getTotal());

        dto.setItems(order.getItems().stream()
                .map(this::toItemDto)
                .collect(Collectors.toSet()));

        return dto;
    }

    private OrderItemDto toItemDto(OrderItem item) {
        OrderItemDto dto = new OrderItemDto();

        dto.setItemId(item.getItem().getId());
        dto.setItemName(item.getItem().getName());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());

        return dto;
    }

    public List<OrderDto> toDtoList(List<OrderEntity> orders) {
        return orders.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
