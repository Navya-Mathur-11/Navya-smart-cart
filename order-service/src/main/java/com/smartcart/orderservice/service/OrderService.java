package com.smartcart.orderservice.service;

import com.smartcart.orderservice.dto.OrderDTO;
import com.smartcart.orderservice.entity.Order;

import java.util.List;

public interface OrderService {

    String placeOrder(OrderDTO orderDTO);

    List<Order> getAllOrders();

    List<Order> getOrdersByUser(Long userId);
}