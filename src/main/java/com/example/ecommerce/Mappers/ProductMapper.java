package com.example.ecommerce.Mappers;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.dto.ProductWithCategoryDTO;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;

public class ProductMapper {
    public static ProductDTO toDto(Product product){
        return ProductDTO.builder()
                .id(product.getId())
                .title(product.getTitle())
                .description(product.getDescription())
                .image(product.getImage())
                .model(product.getModel())
                .brand(product.getBrand())
                .categoryId(product.getCategory().getId())
                .color(product.getColor())
                .price(product.getPrice())
                .popular(product.isPopular())
                .discount(product.getDiscount())
                .build();
    }

    public static Product toEntity(ProductDTO dto, Category category){
        return Product.builder()
                .discount(dto.getDiscount())
                .image(dto.getImage())
                .model(dto.getModel())
                .popular(dto.isPopular())
                .price(dto.getPrice())
                .title(dto.getTitle())
                .color(dto.getColor())
                .brand(dto.getBrand())
                .category(category)
                .description(dto.getDescription())
                .build();
    }
    public static ProductWithCategoryDTO toProductWithCategoryDTO(Product product){
        return ProductWithCategoryDTO.builder()
                .id(product.getId())
                .discount(product.getDiscount())
                .image(product.getImage())
                .model(product.getModel())
                .popular(product.isPopular())
                .price(product.getPrice())
                .title(product.getTitle())
                .color(product.getColor())
                .brand(product.getBrand())
                .category(CategoryMapper.toDto(product.getCategory()))
                .description(product.getDescription())
                .build();
    }
}
