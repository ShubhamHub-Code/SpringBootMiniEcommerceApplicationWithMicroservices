package com.fullstack.controller;

import com.fullstack.entity.Customer;
import com.fullstack.service.ICustomerService;
import com.fullstack.vo.ResponseVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final ICustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<Customer> save(@Valid @RequestBody Customer customer) {
        log.info("@@@@@@@Trying to save customer :" + customer.getCustName());
        return new ResponseEntity<>(customerService.save(customer), HttpStatus.CREATED);
    }

    @GetMapping("/signin/{emailID}/{password}")
    public ResponseEntity<Boolean> signIN(@PathVariable String emailID, @PathVariable String password) {
        return new ResponseEntity<Boolean>(customerService.sign(emailID, password), HttpStatus.OK);
    }

    @GetMapping("/findbyid/{custID}")
    public ResponseEntity<ResponseVO> findByID(@PathVariable long custID) {
        return new ResponseEntity<>(customerService.findByID(custID), HttpStatus.OK);
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Customer>> findAll() {
        return new ResponseEntity<>(customerService.finaAll(), HttpStatus.OK);
    }

    @GetMapping("/findbyname/{custName}")
    public ResponseEntity<List<Customer>> findByName(@PathVariable String custName) {
        return new ResponseEntity<>(customerService.findByName(custName), HttpStatus.OK);
    }

    @GetMapping("/update/{custID}")
    public ResponseEntity<Customer> updateBYID(@PathVariable long custID, @RequestBody Customer customer) {
        return new ResponseEntity<>(customerService.update(custID, customer), HttpStatus.CREATED);
    }

    @PatchMapping("/changeaddress/{custID}/{address}")
    public ResponseEntity<Customer> changeAddress(@PathVariable long custID, @PathVariable String address) {
        return new ResponseEntity<>(customerService.changeAddress(custID, address), HttpStatus.OK);
    }

    @DeleteMapping("/deletebyid/{custID}")
    public ResponseEntity<String> deleteByID(@PathVariable long custID) {
        customerService.deleteByID(custID);
        return new ResponseEntity<>("Record Deleted successfully", HttpStatus.OK);
    }

    @DeleteMapping("/deleteall")
    public ResponseEntity<String> deleteAll() {
        customerService.deleteAll();
        return new ResponseEntity<>("All Record Deleted successfully", HttpStatus.OK);
    }

}
