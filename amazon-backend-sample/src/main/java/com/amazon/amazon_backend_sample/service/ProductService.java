package com.amazon.amazon_backend_sample.service;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.exception.ProductNotFoundException;
import com.amazon.amazon_backend_sample.model.Product;
import com.amazon.amazon_backend_sample.model.Review;

public interface ProductService {

    Product onboardProduct(Product product);

    Product stockUpProduct(Long pId, Long newQuantity) throws ProductNotFoundException;

    Review addReview(Long pId, Long cId, Review r) throws ProductNotFoundException, CustomerNotFoundException;
}
