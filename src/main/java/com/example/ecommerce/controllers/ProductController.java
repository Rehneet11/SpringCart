package com.example.ecommerce.controllers;


import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.dto.ProductWithCategoryDTO;
import com.example.ecommerce.exception.ProductNotFoundException;
import com.example.ecommerce.services.IProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("api/product")
public class ProductController {
    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) throws Exception{
        ProductDTO productDTO =  this.productService.getProductById(id);
        return ResponseEntity.ok(productDTO);


    }

    @PostMapping("")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO dto){
        return ResponseEntity.ok(productService.createProduct(dto));
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ProductWithCategoryDTO> getProductWithCategory(@PathVariable long id) throws IOException{
        ProductWithCategoryDTO dto =productService.getProductWithCategory(id);
        return ResponseEntity.ok(dto);
    }


}
