package com.example.ecommerce.services;

import com.example.ecommerce.dto.CartDTO;

import java.io.IOException;

public interface ICartService {
    CartDTO getCartById(long id) throws IOException;
}
