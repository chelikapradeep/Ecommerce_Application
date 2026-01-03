package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.OrderCreateDto;
import com.example.demo.dto.OrderDto;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.model.OrderEntity;
import com.example.demo.service.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderMapper orderMapper;

    // Create new order
    @PostMapping
    public ResponseEntity<OrderDto> create(@Valid @RequestBody OrderCreateDto dto) {
        OrderEntity order = orderService.createOrder(dto);
        return ResponseEntity.ok(orderMapper.toDto(order));
    }

    // Get order by ID
    @GetMapping("/{id}")
    public OrderDto get(@PathVariable Long id) {
        return orderMapper.toDto(orderService.findById(id));
    }

    // Cancel order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancel(@PathVariable Long id) {
        orderService.cancel(id);
        return ResponseEntity.ok("Order cancelled successfully");
    }

    // List orders by user
    @GetMapping("/user/{userId}")
    public List<OrderDto> listByUser(@PathVariable Long userId) {
        return orderMapper.toDtoList(orderService.listByUser(userId));
    }
}
