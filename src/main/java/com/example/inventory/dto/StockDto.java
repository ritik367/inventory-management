package com.example.inventory.dto;
import lombok.Data;
@Data
public class StockDto {
    private Long id;
    private Long productId;
    private Integer changeQty;
    private String type;
    private String note;
}
