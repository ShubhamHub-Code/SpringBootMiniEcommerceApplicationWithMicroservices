package com.fullstack.controller;

import com.fullstack.entity.Product;
import com.fullstack.service.ProductService;
import jakarta.ws.rs.OPTIONS;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @PostMapping("/save")
    public ResponseEntity<Product> save(@RequestBody Product product) {
        return new ResponseEntity<>(productService.save(product), HttpStatus.CREATED);
    }

    @GetMapping("/findbyid/{productID}")
    public ResponseEntity<Optional<Product>> findByID(@PathVariable long productID) {
        return new ResponseEntity<>(productService.findByID(productID), HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Product>> findAll() {
        return new ResponseEntity<>(productService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/findproductbyname/{productName}")
    public ResponseEntity<List<Product>> findProductByName(@PathVariable String productName) {
        return new ResponseEntity<>(productService.findByProductName(productName), HttpStatus.OK);
    }

}
