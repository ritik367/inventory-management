package com.example.inventory.util;

import com.example.inventory.dto.*;
import com.example.inventory.entity.*;

public class Mapper {

    public static CategoryDto toDto(Category c) {
        if (c==null) return null;
        CategoryDto d = new CategoryDto();
        d.setId(c.getId());
        d.setName(c.getName());
        d.setDescription(c.getDescription());
        return d;
    }

    public static ProductDto toDto(Product p) {
        if (p==null) return null;
        ProductDto d = new ProductDto();
        d.setId(p.getId());
        d.setName(p.getName());
        if (p.getCategory() != null) {
            d.setCategoryId(p.getCategory().getId());
            d.setCategoryName(p.getCategory().getName());
        }
        d.setSku(p.getSku());
        d.setDescription(p.getDescription());
        d.setPrice(p.getPrice());
        d.setQuantity(p.getQuantity());
        return d;
    }

    public static SupplierDto toDto(Supplier s) {
        if (s==null) return null;
        SupplierDto d = new SupplierDto();
        d.setId(s.getId());
        d.setName(s.getName());
        d.setContact(s.getContact());
        d.setEmail(s.getEmail());
        d.setAddress(s.getAddress());
        return d;
    }
}
