package com.challenge.immfly.domain.port;

import com.challenge.immfly.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ProductPort {
    List<Product> findByCategoryId(UUID categoryId);
    Product findById(UUID id);
    UUID updateStock(UUID id, Integer stock);
}

