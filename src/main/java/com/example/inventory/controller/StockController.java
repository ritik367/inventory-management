package com.example.inventory.controller;

import com.example.inventory.dto.StockDto;
import com.example.inventory.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {
    private final StockService service;

    @PostMapping("/record")
    public ResponseEntity<StockDto> record(@RequestBody StockDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.record(dto));
    }
}
