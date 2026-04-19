package com.example.ecommerce.services;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.dto.ProductDTO;

import java.io.IOException;
import java.util.List;

public interface ICategoryService {
    CategoryDTO createCategory(CategoryDTO dto) ;
    List<CategoryDTO> getAllCategories() throws IOException;
    CategoryDTO getByName(String name) throws IOException;
    List<ProductDTO> getAllProductsForACategory(long id) throws IOException;
}
