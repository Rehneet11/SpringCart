package com.example.ecommerce.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FakeStoreProductResponseDTO {
    private int id;
    private String title;
    private float price;
    private String description;
    private String category;
    private String image;

}
