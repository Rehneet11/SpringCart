package com.example.ecommerce.gateway;

import com.example.ecommerce.Mappers.CategoryCoverter;
import com.example.ecommerce.dto.CategoryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.List;

@Component("fakeStoreCategoryRestTemplateGateway")
public class FakeStoreCategoryRestTemplateGateway implements ICategoryGateway {
    @Autowired
    private RestTemplate restTemplate;

    @Value("${fakestore.base_url}")
    private String base_url;

    public List<CategoryDTO> getAllCategories() throws IOException{
        String url = base_url + "products/categories";
        System.out.println("Using Rest Template");
        List<String> responseDTO= restTemplate.getForObject(url,List.class);
        if(responseDTO==null){
            throw new IOException("Failed to Fetch");
        }
        return CategoryCoverter.convertFSDTOtoCategoryDTO(responseDTO);
    }
}
