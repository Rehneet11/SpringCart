package com.example.ecommerce.Mappers;

import com.example.ecommerce.dto.ProductDTO;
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
                .category(product.getCategory())
                .color(product.getColor())
                .price(product.getPrice())
                .popular(product.isPopular())
                .discount(product.getDiscount())
                .build();
    }

    public static Product toEntity(ProductDTO dto){
        return Product.builder()
                .discount(dto.getDiscount())
                .image(dto.getImage())
                .model(dto.getModel())
                .popular(dto.isPopular())
                .price(dto.getPrice())
                .title(dto.getTitle())
                .color(dto.getColor())
                .brand(dto.getBrand())
                .category(dto.getCategory())
                .description(dto.getDescription())
                .build();
    }
}
