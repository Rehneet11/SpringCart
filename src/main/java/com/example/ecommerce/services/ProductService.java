package com.example.ecommerce.services;

import com.example.ecommerce.Mappers.ProductMapper;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class ProductService implements IProductService{
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }


    @Override
    public ProductDTO getProductById(long id) throws IOException {
        return repository.findById(id)
                .map(ProductMapper::toDto)
                .orElseThrow(() -> new IOException("Product Not Found"));
    }

    @Override
    public ProductDTO createProduct(ProductDTO dto) {
        Product product =  repository.save(ProductMapper.toEntity(dto));
        return ProductMapper.toDto(product);
    }
}
