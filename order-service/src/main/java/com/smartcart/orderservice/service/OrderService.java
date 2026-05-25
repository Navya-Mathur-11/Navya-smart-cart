package com.smartcart.orderservice.service;

import com.smartcart.orderservice.dto.OrderDTO;

public interface OrderService {

    String placeOrder(OrderDTO orderDTO);
}