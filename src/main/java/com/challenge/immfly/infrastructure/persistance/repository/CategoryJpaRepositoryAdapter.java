package com.challenge.immfly.infrastructure.persistance.repository;

import com.challenge.immfly.domain.model.Category;
import com.challenge.immfly.domain.port.CategoryPort;
import com.challenge.immfly.infrastructure.persistance.mapper.CategoryJpaRepositoryMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class CategoryJpaRepositoryAdapter implements CategoryPort {

    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryJpaRepositoryMapper categoryJpaRepositoryMapper;

    @Override
    public List<Category> findAll() {
        System.out.println("returned categories " + categoryJpaRepository.findAll().size());
        return categoryJpaRepository.findAll().stream()
                .map(categoryJpaRepositoryMapper::toCategory)
                .toList();
    }
}
