package com.example.ecommerce.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartDTO {
    private  int id;
    private int userId;
    public List<ProductDTO> products;
}
