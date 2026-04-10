package com.challenge.immfly.infrastructure.persistance.mapper;

import com.challenge.immfly.domain.model.Money;
import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.infrastructure.persistance.jpa.ProductJpaEntity;
import org.springframework.stereotype.Component;

import java.net.URI;

@Component
public class ProductJpaRepositoryMapper {


    public ProductJpaEntity toProductJpaEntity(Product product) {
        return new ProductJpaEntity(product.id(),
                product.name(),
                product.imageUrl().toString(),
                product.categoryId(),
                product.money().currency(),
                product.money().price(),
                product.stock()
        );
    }

    public Product toProduct(ProductJpaEntity productJpaEntity) {
        return new Product(productJpaEntity.getId(),
                productJpaEntity.getName(),
                productJpaEntity.getStock(),
                URI.create(productJpaEntity.getImageURL()),
                productJpaEntity.getCategoryId(),
                toMoney(productJpaEntity)
        );
    }

    private Money toMoney(ProductJpaEntity productJpaEntity) {
        return new Money(productJpaEntity.getPriceCurrency(),
                productJpaEntity.getPriceAmount());
    }
}
