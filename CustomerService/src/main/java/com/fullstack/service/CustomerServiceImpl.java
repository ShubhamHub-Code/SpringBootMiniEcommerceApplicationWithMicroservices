package com.fullstack.service;

import com.fullstack.entity.Customer;
import com.fullstack.exception.RecordNotFoundException;
import com.fullstack.repository.CustomerRepository;
import com.fullstack.vo.Order;
import com.fullstack.vo.Product;
import com.fullstack.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements ICustomerService {

    private final CustomerRepository customerRepository;

    private final OrderClient orderClient;

    private final ProductClinet productClinet;

    @Override
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> finaAll() {
        return customerRepository.findAll();
    }

    @Override
    public ResponseVO findByID(long custID) {

        ResponseVO responseVO = new ResponseVO();

        Customer customer = customerRepository.findById(custID).orElseThrow(() -> new RecordNotFoundException("Customer #ID Does Not exist"));

        responseVO.setCustomer(customer);

        Product product = productClinet.findByID(customer.getProductID());

        responseVO.setProduct(product);

        Order order = orderClient.findByID(customer.getOrderID());

        responseVO.setOrder(order);

        return responseVO;
    }

    @Override
    public boolean sign(String email, String pass) {

        boolean flag = false;
        Customer customer = customerRepository.findByCustEmailIDAndCustPass(email, pass);
        if (customer != null) {
            flag = true;
        }
        return flag;
    }

    @Override
    public Customer update(long custID, Customer customer) {

        Customer customer1 = customerRepository.findById(custID).orElseThrow(() -> new RecordNotFoundException("Customer #ID Does Not exist"));

        customer1.setCustAddress(customer.getCustAddress());
        customer1.setCustDOB(customer.getCustDOB());
        customer1.setCustGender(customer.getCustGender());
        customer1.setCustName(customer.getCustName());
        customer1.setCustPass(customer.getCustPass());
        customer1.setCustEmailID(customer.getCustEmailID());
        customer1.setCustContactNumber(customer.getCustContactNumber());
        customer1.setCustDOB(customer.getCustDOB());

        return customerRepository.save(customer1);
    }

    @Override
    public Customer changeAddress(long custID, String custAddress) {
        Customer customer = customerRepository.findById(custID).orElseThrow(() -> new RecordNotFoundException("Customer #ID Does Not exist"));
        customer.setCustAddress(custAddress);
        return customerRepository.save(customer);
    }

    @Override
    public void deleteByID(long custID) {
        customerRepository.deleteById(custID);
    }

    @Override
    public void deleteAll() {
        customerRepository.deleteAll();
    }

    @Override
    public List<Customer> findByName(String custName) {
        return customerRepository.findByCustName(custName);
    }
}
