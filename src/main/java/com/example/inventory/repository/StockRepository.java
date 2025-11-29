package com.example.inventory.repository;

import com.example.inventory.entity.StockTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<StockTransaction, Long> {}
