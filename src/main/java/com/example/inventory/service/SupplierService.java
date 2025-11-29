package com.example.inventory.service;
import com.example.inventory.dto.SupplierDto;
import java.util.List;
public interface SupplierService {
    SupplierDto create(SupplierDto dto);
    SupplierDto update(Long id, SupplierDto dto);
    SupplierDto get(Long id);
    void delete(Long id);
    List<SupplierDto> list();
}
