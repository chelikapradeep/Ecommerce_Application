package com.example.demo.mapper;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.demo.dto.ItemCreateDto;
import com.example.demo.dto.ItemDto;
import com.example.demo.model.Item;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ItemMapper {

    private final ModelMapper modelMapper;

    public ItemDto toDto(Item item) {
        ItemDto dto = modelMapper.map(item, ItemDto.class);

        dto.setCategoryIds(
            item.getCategories().stream()
                .map(c -> c.getId())
                .collect(Collectors.toSet())
        );

        return dto;
    }

    public Item toEntity(ItemCreateDto dto) {
        return modelMapper.map(dto, Item.class);
    }
}
