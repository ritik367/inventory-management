package com.example.inventory.service;
import com.example.inventory.dto.ProductDto;
import org.springframework.data.domain.Page;
public interface ProductService {
    ProductDto create(ProductDto dto);
    ProductDto update(Long id, ProductDto dto);
    ProductDto getById(Long id);
    void delete(Long id);
    Page<ProductDto> list(String q, int page, int size);
}
