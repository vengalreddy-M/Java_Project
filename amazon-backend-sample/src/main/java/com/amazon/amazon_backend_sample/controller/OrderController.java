package com.amazon.amazon_backend_sample.controller;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.exception.OrderNotFoundException;
import com.amazon.amazon_backend_sample.exception.ProductNotFoundException;
import com.amazon.amazon_backend_sample.exception.RequestedQuantityNotAvailableException;
import com.amazon.amazon_backend_sample.model.Address;
import com.amazon.amazon_backend_sample.model.DTO.OrderRequestDTO;
import com.amazon.amazon_backend_sample.model.Order;
import com.amazon.amazon_backend_sample.model.Status;
import com.amazon.amazon_backend_sample.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public Order createOrder(@RequestBody OrderRequestDTO request) throws CustomerNotFoundException, ProductNotFoundException, RequestedQuantityNotAvailableException {
        Order order = orderService.createOrder(request);
        return order;
    }

    @PutMapping("/{id}/cancel")
    public String cancelOrder(@PathVariable Long orderId) throws OrderNotFoundException {
        String status = orderService.cancelOrder(orderId);
        return status;
    }

    @PostMapping("/{id}/update-address")
    public Order updateShippingAddress(@PathVariable("id") Long orderId, @RequestBody Address address) throws OrderNotFoundException {
        Order order = orderService.updateShippingAddress(orderId,address);
        return order;
    }

    @GetMapping("/{id}/track")
    public String trackOrder(@PathVariable Long id) throws OrderNotFoundException {
        String status = orderService.trackOrder(id);
        return status;
    }

    @PutMapping("/{id}/update-status")
    public String updateStatus(@PathVariable Long id, @RequestParam Status status) throws OrderNotFoundException {
        String status1 = orderService.updateStatus(id, status);

        return status1;

    }



    //TODO: Cancel an order
    //TODO: status of an order
    //TODO: update shipping address
}
