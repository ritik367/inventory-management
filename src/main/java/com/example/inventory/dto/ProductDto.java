package com.example.inventory.dto;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductDto {
    private Long id;
    private String name;
    private Long categoryId;
    private String categoryName;
    private String sku;
    private String description;
    private BigDecimal price;
    private Integer quantity;
}

