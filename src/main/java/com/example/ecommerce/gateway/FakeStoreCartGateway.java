package com.example.ecommerce.gateway;

import com.example.ecommerce.Mappers.CartConverter;
import com.example.ecommerce.dto.CartDTO;
import com.example.ecommerce.dto.FakeStoreCartResponseDTO;
import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class FakeStoreCartGateway implements ICartGateway{
    private final OkHttpClient client;
    private final String baseUrl;
    private final CartConverter cartConverter;
    public FakeStoreCartGateway(OkHttpClient client, @Value("${fakestore.base_url}") String baseUrl, CartConverter cartConverter){
        this.client=client;
        this.baseUrl=baseUrl;
        this.cartConverter=cartConverter;
    }
    @Override
    public CartDTO getCartById(Long id) throws IOException {
        Request request = new Request.Builder()
                .url(baseUrl+"/carts/"+id)
                .get()
                .build();
        try (Response response =client.newCall(request).execute()){
            if (!response.isSuccessful()){
                throw new IOException("Failed" + response.code());
            }
            String json=response.body().string();
            Gson gson = new Gson();
            FakeStoreCartResponseDTO apiResponse = gson.fromJson(json, FakeStoreCartResponseDTO.class);
            return cartConverter.convertToCartDto(apiResponse);
        }
    }
}
