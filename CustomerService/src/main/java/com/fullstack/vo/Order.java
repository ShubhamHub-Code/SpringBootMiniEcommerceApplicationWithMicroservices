package com.fullstack.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private long orderID;

    private String orderDescription;

    private LocalDate orderDate;

    private String deliveryAddress;
}
