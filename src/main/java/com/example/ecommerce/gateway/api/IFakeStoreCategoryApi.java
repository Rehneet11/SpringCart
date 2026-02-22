package com.example.ecommerce.gateway.api;

import com.example.ecommerce.dto.CategoryDTO;
import com.example.ecommerce.dto.FakeStoreCategoryResponseDTO;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.http.GET;

import java.io.IOException;
import java.util.List;

@Component
public interface IFakeStoreCategoryApi {
    @GET("products/categories")
    Call<List<String>> getAllFakeCategories() throws IOException;
}
