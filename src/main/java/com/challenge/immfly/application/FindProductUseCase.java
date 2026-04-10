package com.challenge.immfly.application;

import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.domain.port.ProductPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Component
public class FindProductUseCase {

    private final ProductPort productPort;

    public List<Product> findByCategoryId(UUID categoryId) {
        return productPort.findByCategoryId(categoryId);
    }

    public Product findByProductId(UUID productId) {
        return productPort.findById(productId);
    }

}
