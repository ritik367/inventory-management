package com.example.inventory.service.impl;

import com.example.inventory.dto.StockDto;
import com.example.inventory.entity.*;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.*;
import com.example.inventory.service.StockService;
import com.example.inventory.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final ProductRepository productRepo;
    private final StockRepository stockRepo;

    @Override
    public StockDto record(StockDto dto) {
        Product p = productRepo.findById(dto.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        int newQty = (p.getQuantity() == null ? 0 : p.getQuantity()) + dto.getChangeQty();
        p.setQuantity(newQty);
        productRepo.save(p);

        StockTransaction tx = StockTransaction.builder()
                .product(p)
                .changeQty(dto.getChangeQty())
                .type(dto.getType())
                .note(dto.getNote())
                .build();
        StockTransaction saved = stockRepo.save(tx);
        StockDto out = new StockDto();
        out.setId(saved.getId());
        out.setProductId(p.getId());
        out.setChangeQty(saved.getChangeQty());
        out.setNote(saved.getNote());
        out.setType(saved.getType());
        return out;
    }
}
