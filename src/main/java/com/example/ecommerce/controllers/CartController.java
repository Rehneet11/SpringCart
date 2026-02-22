package com.example.ecommerce.controllers;

import com.example.ecommerce.dto.CartDTO;
import com.example.ecommerce.gateway.ICartGateway;
import com.example.ecommerce.services.ICartService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("api/carts")
public class CartController {
    private final ICartService cartService;

    public CartController(ICartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{id}")
    public CartDTO getCart(@PathVariable Long id) throws IOException{
        return this.cartService.getCartById(id);
    }
}
