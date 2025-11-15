package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.vo.ResponseVO;

import java.util.List;

public interface ICustomerService {

    Customer save(Customer customer);

    List<Customer> finaAll();

    ResponseVO findByID(long custID);

    boolean sign(String email, String pass);

    Customer update(long custID, Customer customer);

    Customer changeAddress(long custID, String custAddress);

    void deleteByID(long custID);

    void deleteAll();

    List<Customer> findByName(String custName);
}
