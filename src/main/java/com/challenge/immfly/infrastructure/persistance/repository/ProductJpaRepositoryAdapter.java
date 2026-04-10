package com.challenge.immfly.infrastructure.persistance.repository;

import com.challenge.immfly.domain.exception.ProductNotFoundException;
import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.domain.port.ProductPort;
import com.challenge.immfly.infrastructure.persistance.jpa.ProductJpaEntity;
import com.challenge.immfly.infrastructure.persistance.mapper.ProductJpaRepositoryMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@AllArgsConstructor
public class ProductJpaRepositoryAdapter implements ProductPort {

    private final ProductJpaRepository productJpaRepository;
    private final ProductJpaRepositoryMapper productJpaRepositoryMapper;

    @Override
    public List<Product> findByCategoryId(UUID categoryId) {
        return productJpaRepository.findByCategoryId(categoryId).stream()
                .map(productJpaRepositoryMapper::toProduct)
                .toList();
    }

    @Override
    public Product findById(UUID id) {
        final ProductJpaEntity productJpaEntity = productJpaRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id.toString()));
        return productJpaRepositoryMapper.toProduct(productJpaEntity);
    }

    @Override
    public UUID updateStock(UUID id, Integer stock) {
        final ProductJpaEntity productJpaEntity = productJpaRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id.toString()));
        final Integer stockUpdated = productJpaEntity.getStock() + stock;
        productJpaEntity.setStock(stockUpdated);
        productJpaRepository.save(productJpaEntity);
        return id;
    }
}
