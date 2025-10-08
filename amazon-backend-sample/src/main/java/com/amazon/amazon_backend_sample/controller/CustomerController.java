package com.amazon.amazon_backend_sample.controller;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.model.Customer;
import com.amazon.amazon_backend_sample.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/register")
    public Customer registerCustomer(@RequestBody Customer customer){

        Customer saved = customerService.registerCustomer(customer);
        return saved;
    }

    //TODO: API to update phoneNumber
    @PutMapping("/{cId}/updatephno")
    public Customer updatePhoneNumber(@PathVariable Long cId,@RequestParam String phno) throws CustomerNotFoundException {

        return customerService.updatePhoneNumber(cId,phno);
    }

    @GetMapping("/email")
    public Customer getCustomerByEmail(@RequestParam String email) throws CustomerNotFoundException {
        Customer customer = customerService.getCustomerByEmail(email);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with email " + email + " not found.");
        }
        return customer;
    }

}
