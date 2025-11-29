package com.example.inventory.service.impl;

import com.example.inventory.dto.SupplierDto;
import com.example.inventory.entity.Supplier;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.SupplierRepository;
import com.example.inventory.service.SupplierService;
import com.example.inventory.util.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository repo;

    @Override
    public SupplierDto create(SupplierDto dto) {
        Supplier s = Supplier.builder()
                .name(dto.getName()).contact(dto.getContact()).email(dto.getEmail()).address(dto.getAddress())
                .build();
        return Mapper.toDto(repo.save(s));
    }

    @Override
    public SupplierDto update(Long id, SupplierDto dto) {
        Supplier s = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));
        s.setName(dto.getName()); s.setContact(dto.getContact()); s.setEmail(dto.getEmail()); s.setAddress(dto.getAddress());
        return Mapper.toDto(repo.save(s));
    }

    @Override
    public SupplierDto get(Long id) {
        return Mapper.toDto(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Supplier not found")));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Supplier not found");
        repo.deleteById(id);
    }

    @Override
    public List<SupplierDto> list() {
        return repo.findAll().stream().map(Mapper::toDto).collect(Collectors.toList());
    }
}
