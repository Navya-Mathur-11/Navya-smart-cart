package com.smartcart.orderservice.dto;

import lombok.Data;

@Data
public class OrderDTO {

    private Long userId;

    private Long productId;

    private int quantity;
}