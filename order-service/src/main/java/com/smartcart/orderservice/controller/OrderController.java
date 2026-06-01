package com.smartcart.orderservice.controller;

import com.smartcart.orderservice.dto.OrderDTO;
import com.smartcart.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.smartcart.orderservice.entity.Order;
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public String placeOrder(
            @RequestBody OrderDTO orderDTO) {

        return orderService.placeOrder(orderDTO);
    }
    @GetMapping
public List<Order> getAllOrders() {
    return orderService.getAllOrders();
}

@GetMapping("/user/{userId}")
public List<Order> getOrdersByUser(
        @PathVariable Long userId) {

    return orderService.getOrdersByUser(userId);
}
}