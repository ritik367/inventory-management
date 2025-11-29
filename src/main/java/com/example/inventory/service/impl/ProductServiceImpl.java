package com.example.inventory.service.impl;

import com.example.inventory.dto.ProductDto;
import com.example.inventory.entity.*;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.*;
import com.example.inventory.service.ProductService;
import com.example.inventory.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    @Override
    public ProductDto create(ProductDto dto) {
        Product p = Product.builder()
                .name(dto.getName())
                .sku(dto.getSku())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .quantity(dto.getQuantity() == null ? 0 : dto.getQuantity())
                .build();

        if (dto.getCategoryId() != null) {
            Category cat = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            p.setCategory(cat);
        }
        return Mapper.toDto(productRepo.save(p));
    }

    @Override
    public ProductDto update(Long id, ProductDto dto) {
        Product p = productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        p.setName(dto.getName()); p.setSku(dto.getSku()); p.setDescription(dto.getDescription());
        if (dto.getPrice() != null) p.setPrice(dto.getPrice());
        if (dto.getQuantity() != null) p.setQuantity(dto.getQuantity());
        if (dto.getCategoryId() != null) {
            Category cat = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            p.setCategory(cat);
        }
        return Mapper.toDto(productRepo.save(p));
    }

    @Override
    public ProductDto getById(Long id) {
        return Mapper.toDto(productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found")));
    }

    @Override
    public void delete(Long id) {
        if (!productRepo.existsById(id)) throw new ResourceNotFoundException("Product not found");
        productRepo.deleteById(id);
    }

    @Override
    public Page<ProductDto> list(String q, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Product> ppage = (q==null || q.isBlank()) ? productRepo.findAll(pageable) : productRepo.findByNameContainingIgnoreCase(q, pageable);
        return ppage.map(Mapper::toDto);
    }
}
