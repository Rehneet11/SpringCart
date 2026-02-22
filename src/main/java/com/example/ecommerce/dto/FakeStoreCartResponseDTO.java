package com.example.ecommerce.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FakeStoreCartResponseDTO {
    private  int id;
    private int userId;
    public List<FakeStoreProductResponseDTO> products;
}
