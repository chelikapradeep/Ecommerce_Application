package com.example.demo.service;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.model.Item;

public class ItemSpecs {

    public static Specification<Item> nameContains(String keyword) {
        return (root, query, cb) -> cb.like(
                cb.lower(root.get("name")),
                "%" + keyword.toLowerCase() + "%"
        );
    }

    public static Specification<Item> categoryIdEquals(Long categoryId) {
        return (root, query, cb) -> cb.equal(root.join("categories").get("id"), categoryId);
    }

    public static Specification<Item> priceBetween(BigDecimal min, BigDecimal max) {
        return (root, query, cb) -> {
            if (min != null && max != null) {
                return cb.between(root.get("price"), min, max);
            } else if (min != null) {
                return cb.greaterThanOrEqualTo(root.get("price"), min);
            } else {
                return cb.lessThanOrEqualTo(root.get("price"), max);
            }
        };
    }
}
