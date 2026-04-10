package com.challenge.immfly.infrastructure.persistance.mapper;

import com.challenge.immfly.domain.model.Category;
import com.challenge.immfly.infrastructure.persistance.jpa.CategoryJpaEntity;
import org.springframework.stereotype.Component;


@Component
public class CategoryJpaRepositoryMapper {


    public Category toCategory(CategoryJpaEntity categoryJpaEntity) {
        return new Category(categoryJpaEntity.getId(),
                categoryJpaEntity.getName(),
                categoryJpaEntity.getCategory() != null ? categoryJpaEntity.getCategory().getId() : null);
    }
}
