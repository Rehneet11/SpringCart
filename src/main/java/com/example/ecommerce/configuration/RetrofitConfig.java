package com.example.ecommerce.configuration;

import com.example.ecommerce.gateway.api.IFakeStoreCategoryApi;
import com.example.ecommerce.gateway.api.IFakeStoreProductApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Configuration
public class RetrofitConfig {

    @Value("${fakestore.base_url}")
    private String base_url;
    @Bean
    public Retrofit retrofit(){
        return new Retrofit.Builder()
                .baseUrl(base_url)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Bean
    public IFakeStoreCategoryApi fakeStoreCategoryApi(Retrofit retrofit){
        return retrofit.create(IFakeStoreCategoryApi.class);
    }
    @Bean
    public IFakeStoreProductApi fakeStoreProductApi(Retrofit retrofit) {
        return retrofit.create(IFakeStoreProductApi.class);
    }
}
