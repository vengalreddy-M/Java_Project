package com.amazon.amazon_backend_sample.service;

import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.exception.OrderNotFoundException;
import com.amazon.amazon_backend_sample.exception.ProductNotFoundException;
import com.amazon.amazon_backend_sample.exception.RequestedQuantityNotAvailableException;
import com.amazon.amazon_backend_sample.model.Address;
import com.amazon.amazon_backend_sample.model.DTO.OrderRequestDTO;
import com.amazon.amazon_backend_sample.model.Order;
import com.amazon.amazon_backend_sample.model.Status;

public interface OrderService {

    Order createOrder(OrderRequestDTO request) throws CustomerNotFoundException, ProductNotFoundException, RequestedQuantityNotAvailableException;

    String cancelOrder(Long orderId) throws OrderNotFoundException;

    Order updateShippingAddress(Long orderId, Address address) throws OrderNotFoundException;

    String trackOrder(Long orderId) throws OrderNotFoundException;

    String updateStatus (Long orderId, Status status) throws OrderNotFoundException;

}
