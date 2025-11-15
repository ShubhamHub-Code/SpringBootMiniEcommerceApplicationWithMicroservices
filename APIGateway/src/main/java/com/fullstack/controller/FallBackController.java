package com.fullstack.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class FallBackController {

    @GetMapping("/customerfallback")
    public ResponseEntity<String> customerFallback() {
        return new ResponseEntity<>("Customer Service is down Please try after some time", HttpStatus.OK);
    }

    @GetMapping("/productfallback")
    public ResponseEntity<String> productFallback() {
        return new ResponseEntity<>("product Service is down Please try after some time", HttpStatus.OK);
    }

    @GetMapping("/orderfallback")
    public ResponseEntity<String> orderFallback() {
        return new ResponseEntity<>("Order Service is down Please try after some time", HttpStatus.OK);
    }

    @GetMapping("/ping")
    public ResponseEntity<String> pingURL() {
        return new ResponseEntity<>("ping", HttpStatus.OK);
    }
}
