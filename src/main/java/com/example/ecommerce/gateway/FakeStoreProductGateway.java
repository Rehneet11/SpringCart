package com.example.ecommerce.gateway;

import com.example.ecommerce.Mappers.ProductConverter;
import com.example.ecommerce.dto.FakeStoreProductResponseDTO;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.gateway.api.IFakeStoreProductApi;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class FakeStoreProductGateway implements IProductGateway {
    private final IFakeStoreProductApi fakeStoreProductApi;

    public FakeStoreProductGateway(IFakeStoreProductApi fakeStoreProductApi) {
        this.fakeStoreProductApi = fakeStoreProductApi;
    }

    @Override
    public ProductDTO getProductById(Long id) throws IOException {
        FakeStoreProductResponseDTO responseDTO= this.fakeStoreProductApi.getSpecificProductById(id).execute().body();
        if(responseDTO==null){
            throw new IOException("Failed to Fetch");
        }
        ProductConverter pc= new ProductConverter();
        return pc.convertToProductDto(responseDTO);
    }
}

