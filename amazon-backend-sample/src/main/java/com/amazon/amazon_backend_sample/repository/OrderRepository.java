package com.amazon.amazon_backend_sample.repository;

import com.amazon.amazon_backend_sample.model.Order;
import com.amazon.amazon_backend_sample.model.Status;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends CrudRepository<Order, Long> {

}
