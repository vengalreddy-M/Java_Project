package com.amazon.amazon_backend_sample.service.impl;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.model.Customer;
import com.amazon.amazon_backend_sample.repository.CustomerRepository;
import com.amazon.amazon_backend_sample.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer registerCustomer(Customer customer) {

        Customer saved = customerRepository.save(customer);
        return saved;
    }

    @Override
    public Customer updatePhoneNumber(Long cId, String newNumber) throws CustomerNotFoundException {
        //TODO
        Optional<Customer> optionalCustomer = customerRepository.findById(cId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Customer with id:"+cId+" is not found");
        }
        Customer customer = optionalCustomer.get();
        customer.setPhoneNumber(newNumber);
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerByEmail(String email) {

        Customer saved = customerRepository.findByEmail(email);

        return saved;
    }

}