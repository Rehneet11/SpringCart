package com.example.ecommerce.Mappers;

import com.example.ecommerce.dto.CategoryDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryCoverter {
    public static List<CategoryDTO> convertFSDTOtoCategoryDTO(List<String> responseDTO){
        return responseDTO.stream()
                .map(category -> CategoryDTO.builder().
                        name(category).
                        build())
                .toList();
    }
}
