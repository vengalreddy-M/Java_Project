package com.amazon.amazon_backend_sample.service.impl;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.exception.ProductNotFoundException;
import com.amazon.amazon_backend_sample.model.Customer;
import com.amazon.amazon_backend_sample.model.Product;
import com.amazon.amazon_backend_sample.model.Review;
import com.amazon.amazon_backend_sample.repository.CustomerRepository;
import com.amazon.amazon_backend_sample.repository.ProductRepository;
import com.amazon.amazon_backend_sample.repository.ReviewRepository;
import com.amazon.amazon_backend_sample.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Product onboardProduct(Product product) {

        if(product.getUnitPrice() <= 0){
            throw new IllegalArgumentException("The product price can't be less than or equal to zero");
        }
        Product saved = productRepository.save(product);
        return saved;
    }

    @Override
    public Product stockUpProduct(Long pId, Long newQuantity) throws ProductNotFoundException {
        //TODO
        Optional<Product> optionalProduct = productRepository.findById(pId);
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product with Id:"+pId+" is not found");
        }
        Product product = optionalProduct.get();
        product.setAvailableQuantity(newQuantity+product.getAvailableQuantity());
        return productRepository.save(product);
    }

    @Override
    public Review addReview(Long pId, Long cId, Review review) throws ProductNotFoundException, CustomerNotFoundException {
        Optional<Customer> optionalCustomer = customerRepository.findById(cId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Customer with id: "+cId+" is not found.");
        }
        Optional<Product> optionalProduct = productRepository.findById(pId);
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product with Id:"+pId+" is not found");
        }
        Customer customer = optionalCustomer.get();
        Product product = optionalProduct.get();
        if(review.getRatingOnScaleFive()>5.0 || review.getRatingOnScaleFive()<0.0){
            throw new IllegalArgumentException("Rating in the review cannot be less than 0.0 and greater than 5");
        }
        review.setCustomer(customer);
        review.setProduct(product);
        return reviewRepository.save(review);
    }
}