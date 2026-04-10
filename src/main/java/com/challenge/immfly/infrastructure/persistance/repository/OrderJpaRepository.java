package com.challenge.immfly.infrastructure.persistance.repository;

import com.challenge.immfly.infrastructure.persistance.jpa.OrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderJpaEntity, UUID>,
        JpaSpecificationExecutor<OrderJpaEntity> {

    Optional<OrderJpaEntity> findByIdAndStatus(UUID id, String status);

    @Query("select o from OrderJpaEntity o where o.buyerDetailsJpaEntity.seatLetter = ?1 and o.buyerDetailsJpaEntity.seatNumber = ?2 and o.status = ?3")
    Optional<OrderJpaEntity> findBySeatLetterAndSeatNumberAndStatus(String seatLetter, String seatNumber, String status);
}
