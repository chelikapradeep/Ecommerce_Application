package com.example.demo.config;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.model.*;
import com.example.demo.repository.*;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        // --- USERS ---
        if (userRepository.count() == 0) {
            User u1 = new User(null, "john@example.com", "1234", "John");
            User u2 = new User(null, "alice@example.com", "1234", "Alice");
            userRepository.saveAll(List.of(u1, u2));
        }

        // --- CATEGORIES ---
        if (categoryRepository.count() == 0) {
            Category electronics = new Category(null, "Electronics", null, Set.of());
            Category books = new Category(null, "Books", null, Set.of());
            categoryRepository.saveAll(List.of(electronics, books));
        }

        // Reload categories after save
        List<Category> categories = categoryRepository.findAll();
        Category electronics = categories.stream().filter(c -> c.getName().equals("Electronics")).findFirst().get();
        Category books = categories.stream().filter(c -> c.getName().equals("Books")).findFirst().get();

        // --- ITEMS ---
        if (itemRepository.count() == 0) {
            Item i1 = new Item(null, "Laptop", "Core i5 Laptop", BigDecimal.valueOf(55000), 10, "SKU1", Set.of(electronics));
            Item i2 = new Item(null, "Book: Java", "Learn Java", BigDecimal.valueOf(499), 50, "SKU2", Set.of(books));
            Item i3 = new Item(null, "Headphones", "Wireless Bluetooth", BigDecimal.valueOf(1999), 30, "SKU3", Set.of(electronics));

            itemRepository.saveAll(List.of(i1, i2, i3));
        }

        System.out.println(">>> Sample data loaded successfully.");
    }
}
