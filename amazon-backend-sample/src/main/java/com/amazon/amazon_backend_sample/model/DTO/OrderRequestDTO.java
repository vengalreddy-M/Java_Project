package com.amazon.amazon_backend_sample.model.DTO;

import com.amazon.amazon_backend_sample.model.Address;
import com.amazon.amazon_backend_sample.model.OrderItem;
import com.amazon.amazon_backend_sample.model.Payment;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Getter
@Setter
public class OrderRequestDTO {

    private Long customerId;

    private Set<OrderItemDTO> items;

    private Address shippingAddress;

    private Payment payment;

}
