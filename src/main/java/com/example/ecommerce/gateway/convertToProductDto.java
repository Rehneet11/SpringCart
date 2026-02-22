package com.example.ecommerce.gateway;

import com.example.ecommerce.dto.FakeStoreProductResponseDTO;
import com.example.ecommerce.dto.ProductDTO;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
class ProductConverter{
    public ProductDTO convertToProductDto(FakeStoreProductResponseDTO response){
        return ProductDTO.builder()
                .id(response.getId())
                .price(response.getPrice())
                .title(response.getTitle())
                .description(response.getDescription())
                .build();
    }

    public List<ProductDTO> convertToList(List<FakeStoreProductResponseDTO> responseDTOS){
        return  responseDTOS.stream().map(this::convertToProductDto).toList();
    }
}
