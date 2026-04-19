package com.example.ecommerce.controllers;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.exception.CategoryNotFoundException;
import com.example.ecommerce.services.ICategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/category")
public class CategoryController {
    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }


    @PostMapping("")
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO dto){
        return ResponseEntity.ok(categoryService.createCategory(dto));
    }

    @GetMapping("")
    public ResponseEntity<?> getAllCategories(@RequestParam(required = false) String name) throws IOException{
        if (name!=null && !name.isBlank()){
            CategoryDTO categoryDTO= categoryService.getByName(name);
            return ResponseEntity.ok(categoryDTO);
        }
        List<CategoryDTO> result= this.categoryService.getAllCategories();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}/products")
    public List<ProductDTO> getAllProductsForACategory(@PathVariable long id) throws IOException{
        return this.categoryService.getAllProductsForACategory(id);
    }


}
