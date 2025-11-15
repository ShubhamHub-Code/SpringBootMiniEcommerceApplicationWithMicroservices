package com.fullstack.service;

import com.fullstack.entity.Order;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IOrderService {

    Order save(Order order);

    Optional<Order>findByID(long orderID);

    List<Order> findAll();

}
