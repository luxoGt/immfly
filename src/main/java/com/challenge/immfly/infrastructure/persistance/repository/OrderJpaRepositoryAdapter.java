package com.challenge.immfly.infrastructure.persistance.repository;

import com.challenge.immfly.domain.exception.OrderNotFoundException;
import com.challenge.immfly.domain.model.Order;
import com.challenge.immfly.domain.model.OrderStatus;
import com.challenge.immfly.domain.port.OrderPort;
import com.challenge.immfly.infrastructure.persistance.jpa.OrderJpaEntity;
import com.challenge.immfly.infrastructure.persistance.mapper.OrderJpaRepositoryMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@AllArgsConstructor
public class OrderJpaRepositoryAdapter implements OrderPort {

    private final OrderJpaRepository orderJpaRepository;
    private final OrderJpaRepositoryMapper orderJpaRepositoryMapper;


    @Override
    public Order findByIdAndByStatus(UUID orderId,
                                     String status) {
        final OrderJpaEntity orderJpa = orderJpaRepository.findByIdAndStatus(orderId, status)
                .orElseThrow(() ->
                        new OrderNotFoundException(orderId, OrderStatus.OPEN.name()));
        return orderJpaRepositoryMapper.toOrder(orderJpa);
    }

    @Override
    public Optional<Order> findByLetterBySeatByStatus(String number,
                                                      String letter,
                                                      String status) {
        final Optional<OrderJpaEntity> orderJpa = orderJpaRepository
                .findBySeatLetterAndSeatNumberAndStatus(letter, number, status);
        return orderJpa.map(orderJpaRepositoryMapper::toOrder);
    }


    @Override
    public Order create(Order order) {
        final OrderJpaEntity entity = orderJpaRepositoryMapper.toOrderJpaEntity(order);
        orderJpaRepository.save(entity);
        return orderJpaRepositoryMapper.toOrder(entity);
    }

    @Override
    public Order update(Order order) {
        final OrderJpaEntity orderJpa = orderJpaRepository.findById(order.getId())
                .orElseThrow(() -> new OrderNotFoundException(order.getId()));

        final OrderJpaEntity orderJpaMerged = orderJpaRepositoryMapper.merge(orderJpa, order);
        orderJpaRepository.save(orderJpaMerged);
        return orderJpaRepositoryMapper.toOrder(orderJpaMerged);
    }
}
