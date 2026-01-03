package com.example.demo.controller;

import java.math.BigDecimal;

import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ItemCreateDto;
import com.example.demo.dto.ItemDto;
import com.example.demo.mapper.ItemMapper;
import com.example.demo.model.Item;
import com.example.demo.service.ItemService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;
    private final ItemMapper itemMapper;

    // GET all items with search & filters
    @GetMapping
    public Page<ItemDto> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        Page<Item> items = itemService.search(q, categoryId, minPrice, maxPrice, pageable);
        return items.map(itemMapper::toDto);
    }

    // GET /api/items/{id}
    @GetMapping("/{id}")
    public ItemDto get(@PathVariable Long id) {
        return itemMapper.toDto(itemService.findById(id));
    }

    // POST /api/items
    @PostMapping
    public ResponseEntity<ItemDto> create(@Valid @RequestBody ItemCreateDto dto) {
        Item saved = itemService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(itemMapper.toDto(saved));
    }
}
