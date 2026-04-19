package com.example.ecommerce.services;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.dto.ProductWithCategoryDTO;

import java.io.IOException;

public interface IProductService {
    ProductDTO getProductById(long id) throws IOException;
    ProductDTO createProduct(ProductDTO dto);
    ProductWithCategoryDTO getProductWithCategory(long id) throws IOException;
}
