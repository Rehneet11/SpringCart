package com.example.ecommerce.services;

import com.example.ecommerce.controllers.CartController;
import com.example.ecommerce.dto.CartDTO;
import com.example.ecommerce.gateway.ICartGateway;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class FakeStoreCartService implements ICartService {
    private final ICartGateway cartGateway;

    public FakeStoreCartService(ICartGateway cartGateway) {
        this.cartGateway = cartGateway;
    }

    @Override
    public CartDTO getCartById(long id) throws IOException {
        return this.cartGateway.getCartById(id);
    }
}
