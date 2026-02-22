package com.example.ecommerce.gateway;

import com.example.ecommerce.dto.CartDTO;

import java.io.IOException;

public interface ICartGateway {
    CartDTO getCartById(Long id) throws IOException;
}
