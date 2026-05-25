package com.smartcart.orderservice.controller;

import com.smartcart.orderservice.dto.OrderDTO;
import com.smartcart.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
}