package com.example.inventory.controller;

import com.example.inventory.dto.SupplierDto;
import com.example.inventory.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
public class SupplierController {
    private final SupplierService service;

    @PostMapping public ResponseEntity<SupplierDto> create(@RequestBody SupplierDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping public List<SupplierDto> list(){ return service.list(); }

    @GetMapping("/{id}") public SupplierDto get(@PathVariable Long id){ return service.get(id); }

    @PutMapping("/{id}") public SupplierDto update(@PathVariable Long id,@RequestBody SupplierDto dto){ return service.update(id,dto); }

    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
