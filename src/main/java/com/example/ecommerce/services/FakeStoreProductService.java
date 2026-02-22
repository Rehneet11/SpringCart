package com.example.ecommerce.services;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.gateway.IProductGateway;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class FakeStoreProductService implements IProductService{
    private final IProductGateway productGateway;

    public FakeStoreProductService(IProductGateway productGateway) {
        this.productGateway = productGateway;
    }


    @Override
    public ProductDTO getProductById(long id) throws IOException {
        return this.productGateway.getProductById(id);
    }
}
