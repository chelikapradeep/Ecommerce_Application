package com.example.demo.service;

import java.math.BigDecimal;
import java.util.HashSet;

import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderCreateDto;
import com.example.demo.model.*;
import com.example.demo.repository.*;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ItemRepository itemRepository;

    public OrderEntity createOrder(OrderCreateDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        OrderEntity order = new OrderEntity();
        order.setUser(user);
        order.setItems(new HashSet<>());

        BigDecimal total = BigDecimal.ZERO;

        for (var reqItem : dto.getItems()) {

            Item item = itemRepository.findById(reqItem.getItemId())
                    .orElseThrow(() -> new EntityNotFoundException("Item not found: " + reqItem.getItemId()));

            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setItem(item);
            oi.setQuantity(reqItem.getQuantity());
            oi.setPrice(item.getPrice());

            order.getItems().add(oi);

            total = total.add(item.getPrice().multiply(BigDecimal.valueOf(reqItem.getQuantity())));
        }

        order.setTotal(total);
        order.setStatus(OrderStatus.CREATED);

        return orderRepository.save(order);
    }

    public OrderEntity findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
    }

    public void cancel(Long id) {
        OrderEntity order = findById(id);
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    public java.util.List<OrderEntity> listByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return orderRepository.findByUser(user);
    }
}
