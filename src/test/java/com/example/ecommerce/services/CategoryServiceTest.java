package com.example.ecommerce.services;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.entity.Category;
import com.example.ecommerce.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    private  CategoryDTO categoryDTO;
    private  Category category1;
    private  Category category2;

    @BeforeEach
    void setUp(){
        category1 = Category.builder().name("Electronics").description("Electrical Items").build();
        category1.setId(1L);
        category2 = Category.builder().name("Books").description("Reading Items").build();
        category2.setId(2L);
        categoryDTO = CategoryDTO.builder().name("Electronics").description("Electric Items").build();
    }

    @Test
    @DisplayName("Should Return All Categories successfully")
    void getAllCategories_shouldReturnAllCategories() throws IOException {
        // Arrange
        List<Category> categories = new ArrayList<>();
        categories.add(category1);
        categories.add(category2);

        when(categoryRepository.findAll()).thenReturn(categories);

        //ACT
        List<CategoryDTO> result = categoryService.getAllCategories();

        //ASSERT
        assertEquals(2, result.size());
        verify(categoryRepository,times(1)).findAll();
    }

    @Test
    @DisplayName("Should Return Category Based on Name Given")
    void getCategoryByName_shouldReturnCategoryBasedOnName() throws IOException{

        when(categoryRepository.findByName("Electronics")).thenReturn(Optional.of(category1));
        when(categoryRepository.findByName("Books")).thenReturn(Optional.of(category2));

        CategoryDTO result1 = categoryService.getByName("Electronics");
        CategoryDTO result2 = categoryService.getByName("Books");

        assertEquals(category1.getDescription(),result1.getDescription());
        assertEquals(category2.getDescription(),result2.getDescription());

    }


    @Test
    @DisplayName("Should return empty list when no categories exist")
    void getAllCategories_shouldReturnEmptyListWhenNoCategoriesExist() throws  IOException{
        when(categoryRepository.findAll()).thenReturn(new ArrayList<>());
        List<CategoryDTO> result = categoryService.getAllCategories();
        assertEquals(0,result.size());
        verify(categoryRepository,times(1)).findAll();
    }

    @Test
    @DisplayName("Should Return Category after Creating it successfully")
    void createCategory_shouldReturnCategory(){

        when(categoryRepository.save(any(Category.class))).thenReturn(category1);

        CategoryDTO result = categoryService.createCategory(categoryDTO);

        assertEquals("Electronics",result.getName());
        verify(categoryRepository,times(1)).save(any(Category.class));
    }


}
