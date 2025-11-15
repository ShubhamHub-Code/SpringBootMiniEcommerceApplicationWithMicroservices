package com.fullstack.service;

import com.fullstack.entity.Order;
import com.fullstack.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;

    @Override
    public Order save(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public Optional<Order> findByID(long orderID) {
        return orderRepository.findById(orderID);
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
