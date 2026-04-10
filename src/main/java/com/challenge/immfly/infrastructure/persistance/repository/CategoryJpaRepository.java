package com.challenge.immfly.infrastructure.persistance.repository;

import com.challenge.immfly.infrastructure.persistance.jpa.CategoryJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CategoryJpaRepository extends JpaRepository<CategoryJpaEntity, UUID>,
        JpaSpecificationExecutor<CategoryJpaEntity> {
}
