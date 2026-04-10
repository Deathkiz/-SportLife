package com.dosw.Sportlife.core.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private String id;

    private String name;
    private String description;
    private String category;
    private float price;
    private Integer stock;
    private List<String> images;
    private ProductStatus status;
    private LocalDateTime createdAt;
}
