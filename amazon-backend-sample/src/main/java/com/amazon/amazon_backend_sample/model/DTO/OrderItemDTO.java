package com.amazon.amazon_backend_sample.model.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemDTO {

    private Long productId;

    private Long requestedQuantity;

}
