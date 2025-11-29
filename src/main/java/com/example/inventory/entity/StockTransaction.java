package com.example.inventory.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name="stock_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name="product_id")
    private Product product;

    private Integer changeQty; // + incoming, - outgoing
    private String type; // PURCHASE, SALE, ADJUSTMENT
    private String note;
    private LocalDateTime createdAt = LocalDateTime.now();
}
