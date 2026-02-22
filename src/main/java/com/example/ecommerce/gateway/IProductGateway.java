package com.example.ecommerce.gateway;

import com.example.ecommerce.dto.ProductDTO;

import java.io.IOException;

public interface IProductGateway {
    ProductDTO getProductById(Long id) throws IOException;
}
