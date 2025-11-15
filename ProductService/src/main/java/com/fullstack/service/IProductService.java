package com.fullstack.service;

import com.fullstack.entity.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    Product save(Product product);

    Optional<Product>findByID(long productID);

    List<Product>findAll();

    List<Product>findByProductName(String productName);
}
