package com.example.ecommerce.services;

import com.example.ecommerce.Mappers.CategoryMapper;
import com.example.ecommerce.Mappers.ProductMapper;
import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exception.CategoryNotFoundException;
import com.example.ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService implements ICategoryService{
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }



    @Override
    public CategoryDTO createCategory(CategoryDTO dto) {
        Category category = repository.save(CategoryMapper.toEntity(dto));
        return CategoryMapper.toDto(category);
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        List<Category> categories = repository.findAll();
        List<CategoryDTO> dtos = new ArrayList<>();
        for(Category category : categories){
            CategoryDTO dto = CategoryMapper.toDto(category);
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public CategoryDTO getByName(String name) throws IOException {
        Category category = repository.findByName(name)
                .orElseThrow(()-> new CategoryNotFoundException("Category " + name+ "Not Found"));
        return CategoryMapper.toDto(category);
    }

    @Override
    public List<ProductDTO> getAllProductsForACategory(long id) throws IOException {
        Category category = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category Not Found"));
        List<Product> productList = category.getProducts();
        List<ProductDTO> productDTOS = new ArrayList<>();
        for (Product product : productList){
            ProductDTO dto = ProductMapper.toDto(product);
            productDTOS.add(dto);
        }
        return productDTOS;
    }

}
