package com.example.ecommerce.Mappers;

import com.example.ecommerce.dto.CartDTO;
import com.example.ecommerce.dto.FakeStoreCartResponseDTO;
import com.example.ecommerce.dto.ProductDTO;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class CartConverter {
    private final ProductConverter productConverter;

    public CartConverter(ProductConverter productConverter) {
        this.productConverter = productConverter;
    }

    public CartDTO convertToCartDto(FakeStoreCartResponseDTO responseDTO) throws IOException{
        List<ProductDTO> productDTOS = productConverter.convertToList(responseDTO.getProducts());
        CartDTO cartDTO = new CartDTO();
        cartDTO.setId(responseDTO.getId());
        cartDTO.setUserId(responseDTO.getUserId());
        cartDTO.setProducts(productDTOS);
        return cartDTO;
    }
}
