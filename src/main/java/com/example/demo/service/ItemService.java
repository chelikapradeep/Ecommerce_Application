package com.example.demo.service;

import java.math.BigDecimal;
import java.util.HashSet;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ItemCreateDto;
import com.example.demo.mapper.ItemMapper;
import com.example.demo.model.Category;
import com.example.demo.model.Item;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ItemRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final ItemMapper itemMapper;

    public Page<Item> search(String q, Long categoryId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {

        Specification<Item> spec = Specification.where(null);

        if (q != null && !q.isBlank())
            spec = spec.and(ItemSpecs.nameContains(q));

        if (categoryId != null)
            spec = spec.and(ItemSpecs.categoryIdEquals(categoryId));

        if (minPrice != null || maxPrice != null)
            spec = spec.and(ItemSpecs.priceBetween(minPrice, maxPrice));

        return itemRepository.findAll(spec, pageable);
    }

    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Item not found: " + id));
    }

    public Item create(ItemCreateDto dto) {
        Item item = itemMapper.toEntity(dto);

        item.setCategories(new HashSet<>());

        if (dto.getCategoryIds() != null) {
            for (Long cid : dto.getCategoryIds()) {
                Category c = categoryRepository.findById(cid)
                        .orElseThrow(() -> new EntityNotFoundException("Category not found: " + cid));
                item.getCategories().add(c);
            }
        }

        return itemRepository.save(item);
    }
}
