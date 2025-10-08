package com.amazon.amazon_backend_sample.service;


import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.model.Customer;

public interface CustomerService {

    Customer registerCustomer(Customer customer);

    Customer updatePhoneNumber(Long cId, String newNumber) throws CustomerNotFoundException;

    Customer getCustomerByEmail(String email);



}

