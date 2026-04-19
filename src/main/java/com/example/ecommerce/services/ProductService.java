package com.example.ecommerce.services;

import com.example.ecommerce.Mappers.ProductMapper;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.dto.ProductWithCategoryDTO;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exception.CategoryNotFoundException;
import com.example.ecommerce.exception.ProductNotFoundException;
import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class ProductService implements IProductService{
    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository repository, CategoryRepository categoryRepository) {

        this.repository = repository;
        this.categoryRepository=categoryRepository;
    }


    @Override
    public ProductDTO getProductById(long id) throws IOException {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID "+ id +" Not Found"));
        ProductDTO dto = ProductMapper.toDto(product);
        return dto;
    }

    @Override
    public ProductDTO createProduct(ProductDTO dto) {
        Category category =categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(()-> new CategoryNotFoundException("Category with ID:" + dto.getCategoryId() + " Not Found"));

        Product product =  repository.save(ProductMapper.toEntity(dto,category));
        return ProductMapper.toDto(product);
    }

    @Override
    public ProductWithCategoryDTO getProductWithCategory(long id) throws IOException {
        Product product =repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
        return ProductMapper.toProductWithCategoryDTO(product);
    }
}
