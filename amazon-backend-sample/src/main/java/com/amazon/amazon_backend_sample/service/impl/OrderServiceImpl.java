package com.amazon.amazon_backend_sample.service.impl;

import com.amazon.amazon_backend_sample.constants.AmazonConstants;
import com.amazon.amazon_backend_sample.exception.CustomerNotFoundException;
import com.amazon.amazon_backend_sample.exception.OrderNotFoundException;
import com.amazon.amazon_backend_sample.exception.ProductNotFoundException;
import com.amazon.amazon_backend_sample.exception.RequestedQuantityNotAvailableException;
import com.amazon.amazon_backend_sample.model.*;
import com.amazon.amazon_backend_sample.model.DTO.OrderItemDTO;
import com.amazon.amazon_backend_sample.model.DTO.OrderRequestDTO;
import com.amazon.amazon_backend_sample.repository.CustomerRepository;
import com.amazon.amazon_backend_sample.repository.OrderRepository;
import com.amazon.amazon_backend_sample.repository.ProductRepository;
import com.amazon.amazon_backend_sample.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static com.amazon.amazon_backend_sample.constants.AmazonConstants.*;
import static com.amazon.amazon_backend_sample.model.Status.DELIVERED;
import static com.amazon.amazon_backend_sample.model.Status.SHIPPED;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order createOrder(OrderRequestDTO request) throws CustomerNotFoundException, ProductNotFoundException, RequestedQuantityNotAvailableException {
        Long cId = request.getCustomerId();
        Optional<Customer> optionalCustomer = customerRepository.findById(cId);
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Customer with Id: "+cId+" is not found.");
        }
        Order order = new Order();
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(Status.CREATED);
        order.setShippingAddress(request.getShippingAddress());
        order.setCustomer(optionalCustomer.get());
        Set<OrderItem> orderItems = new HashSet<>();

        Double tax = 0.0;
        Double subTotal = 0.0;

        List<Product> updatedProducts = new ArrayList<>();

        for(OrderItemDTO item: request.getItems()){
            Long pId = item.getProductId();
            Optional<Product> optionalProduct = productRepository.findById(pId);
            if(optionalProduct.isEmpty()){
                throw new ProductNotFoundException("Product with Id: "+pId+" is not found.");
            }
            Product product = optionalProduct.get();
            Long availableQuantity = product.getAvailableQuantity();

            if (availableQuantity == null) {
                throw new IllegalStateException("Available quantity is null for product: " + pId);
            }

            if(item.getRequestedQuantity() > availableQuantity){
                throw new RequestedQuantityNotAvailableException("Requested quantity for the product with Id: "+pId+" is not available.");
            }

            OrderItem oItem = new OrderItem();
            oItem.setOrder(order);
            oItem.setProduct(product);
            oItem.setOrderedQuantity(item.getRequestedQuantity());
            orderItems.add(oItem);

            Double unitPrice = product.getUnitPrice();
            if (unitPrice == null) {
                unitPrice = 0.0;
            }

            if(TAXABLE_CATEGORIES.contains(product.getCategory())){
                Double price = item.getRequestedQuantity() * unitPrice;
                tax += price * TAX_PERCENT;
            }
            subTotal += item.getRequestedQuantity() * unitPrice;

            Long newQuantity = availableQuantity - item.getRequestedQuantity();
            product.setAvailableQuantity(newQuantity);
            updatedProducts.add(product);
        }

        order.setItems(orderItems);
        Payment payment = request.getPayment();
        String referenceCode = processPayment(payment);
        payment.setReferenceCode(referenceCode);
        order.setPayment(payment);

        order.setSubTotal(subTotal);
        order.setTax(tax);
        order.setShippingCharges(SHIPPING_CHARGES);
        order.setTotalPrice(subTotal + tax + SHIPPING_CHARGES);

        productRepository.saveAll(updatedProducts);

        return orderRepository.save(order);
    }

    private String processPayment(Payment payment){
        System.out.println("payment gateway called..");
        return "QWERTY123";
    }


    @Override
    public String cancelOrder(Long orderId) throws OrderNotFoundException {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isEmpty()) {
            throw new OrderNotFoundException("Order with id: " + orderId + " is not found.");
        }

        Order order = null;
        if (order.getStatus() == Status.DELIVERED || order.getStatus() == SHIPPED) {
            throw new OrderNotFoundException("order shipped cant cancel" + order.getStatus());
        }

        order = optionalOrder.get();
        List<Product> updatedProducts = new ArrayList<>();
        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            Long availableQuantity = product.getAvailableQuantity();
            if (availableQuantity == null) {
                availableQuantity = 0L;
            }
            Long newQuantity = availableQuantity + item.getOrderedQuantity();
            product.setAvailableQuantity(newQuantity);
            updatedProducts.add(product);
        }
        productRepository.saveAll(updatedProducts);
        orderRepository.deleteById(orderId);

        return "Order with id: " + orderId + " is cancelled successfully.";
    }

    @Override
    public Order updateShippingAddress(Long orderId, Address address) throws OrderNotFoundException {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if(optionalOrder.isEmpty()){
            throw new OrderNotFoundException("Order with id: "+orderId+" is not found.");
        }
        Order order = optionalOrder.get();
        order.setShippingAddress(address);
        return orderRepository.save(order);
    }

    @Override
    public String trackOrder(Long orderId) throws OrderNotFoundException {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if(optionalOrder.isEmpty()){
            throw new OrderNotFoundException("Order with id: "+orderId+" is not found.");
        }
        Order order = optionalOrder.get();
        return "Your Order with id: " + orderId + " status is " + order.getStatus() + ".";
    }

    @Override
    public String updateStatus(Long orderId, Status status) throws OrderNotFoundException {
        Optional<Order> optionalOrder1 = orderRepository.findById(orderId);
        if(optionalOrder1.isEmpty()){
            throw new OrderNotFoundException("Order with id: "+orderId+" is not found.");
        }
        Order order1 = optionalOrder1.get();
        order1.setStatus(status);
        orderRepository.save(order1);

        return "status changed to:" +order1.getStatus() ;


    }
}