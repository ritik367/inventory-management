package com.example.inventory.service.impl;

import com.example.inventory.dto.CategoryDto;
import com.example.inventory.entity.Category;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.CategoryRepository;
import com.example.inventory.service.CategoryService;
import com.example.inventory.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;

    @Override
    public CategoryDto create(CategoryDto dto) {
        Category c = Category.builder().name(dto.getName()).description(dto.getDescription()).build();
        return Mapper.toDto(repo.save(c));
    }

    @Override
    public CategoryDto update(Long id, CategoryDto dto) {
        Category c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        c.setName(dto.getName()); c.setDescription(dto.getDescription());
        return Mapper.toDto(repo.save(c));
    }

    @Override
    public CategoryDto get(Long id) {
        return Mapper.toDto(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found")));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Category not found");
        repo.deleteById(id);
    }

    @Override
    public List<CategoryDto> list() {
        return repo.findAll().stream().map(Mapper::toDto).collect(Collectors.toList());
    }
}
