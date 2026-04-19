package com.example.ecommerce.Mappers;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.entity.Category;

public class CategoryMapper {
    public static CategoryDTO toDto(Category category){
        return CategoryDTO.builder()
                .name(category.getName())
                .description(category.getDescription())
                .id(category.getId())
                .build();
    }
    public static Category toEntity(CategoryDTO dto){
        return Category.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }
}
