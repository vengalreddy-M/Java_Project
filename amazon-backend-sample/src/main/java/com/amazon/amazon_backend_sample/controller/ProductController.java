package com.amazon.amazon_backend_sample.controller;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.exception.ProductNotFoundException;
import com.amazon.amazon_backend_sample.model.Product;
import com.amazon.amazon_backend_sample.model.Review;
import com.amazon.amazon_backend_sample.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
     private ProductService productService;

    @PostMapping("/onboard")
    public Product onboardProduct(@RequestBody Product product){

        Product saved = productService.onboardProduct(product);
        return saved;
    }

    //TODO: API for stock up
    @PutMapping("/{pId}/stockup")
    public Product stockUpProduct(@PathVariable Long pId, @RequestParam Long quantity) throws ProductNotFoundException {

        return productService.stockUpProduct(pId,quantity);
    }

    //TODO: adding review to product
    @PostMapping("/{pId}/{cId}/addreview")
    public Review addReview(@PathVariable Long pId,@PathVariable Long cId,@RequestBody Review review) throws ProductNotFoundException, CustomerNotFoundException {
        return productService.addReview(pId,cId,review);
    }
}
