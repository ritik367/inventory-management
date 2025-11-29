package com.example.inventory.service;
import com.example.inventory.dto.CategoryDto;
import java.util.List;

public interface CategoryService {
    CategoryDto create(CategoryDto dto);
    CategoryDto update(Long id, CategoryDto dto);
    CategoryDto get(Long id);
    void delete(Long id);
    List<CategoryDto> list();
}
