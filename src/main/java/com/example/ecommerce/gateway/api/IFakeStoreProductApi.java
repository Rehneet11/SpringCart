package com.example.ecommerce.gateway.api;

import com.example.ecommerce.dto.FakeStoreProductResponseDTO;
import org.springframework.stereotype.Component;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

import java.io.IOException;

@Component
public interface IFakeStoreProductApi {
    @GET("products/{id}")
    Call<FakeStoreProductResponseDTO> getSpecificProductById(@Path("id") Long id) throws IOException;
}
