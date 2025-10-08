package com.amazon.amazon_backend_sample.repository;

import com.amazon.amazon_backend_sample.model.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends CrudRepository<Customer, Long> {
    Customer findByEmail(String email);

}
