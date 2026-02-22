package com.example.ecommerce.services;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.dto.ProductDTO;

import java.io.IOException;
import java.util.List;

public interface IProductService {
    ProductDTO getProductById(long id) throws IOException;
}
