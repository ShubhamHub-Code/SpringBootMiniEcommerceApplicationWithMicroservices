package com.fullstack.controller;

import com.fullstack.entity.Order;
import com.fullstack.service.IOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final IOrderService orderService;

    @PostMapping("/save")
    public ResponseEntity<Order> save(@RequestBody Order order) {
        log.info("Record added OrderID : " + order.getOrderID());
        return new ResponseEntity<>(orderService.save(order), HttpStatus.CREATED);
    }

    @GetMapping("/findbyid/{orderID}")
    public ResponseEntity<Optional<Order>> findByID(@PathVariable long orderID) {
        log.info("find order for :"+orderID);
        return new ResponseEntity<>(orderService.findByID(orderID), HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Order>> findAll() {
        return new ResponseEntity<>(orderService.findAll(), HttpStatus.OK);
    }

}
