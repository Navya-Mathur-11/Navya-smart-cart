package com.smartcart.orderservice.service;

import com.smartcart.orderservice.dto.OrderDTO;
import com.smartcart.orderservice.dto.ProductResponse;
import com.smartcart.orderservice.entity.Order;
import com.smartcart.orderservice.feign.ProductClient;
import com.smartcart.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.List;

import com.smartcart.orderservice.entity.Order;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final ProductClient productClient;
@Override
public List<Order> getAllOrders() {
    return orderRepository.findAll();
}

@Override
public List<Order> getOrdersByUser(Long userId) {
    return orderRepository.findByUserId(userId);
}
    @Override
@CircuitBreaker(
        name = "productService",
        fallbackMethod = "fallbackPlaceOrder"
)
    public String placeOrder(OrderDTO orderDTO) {

        ProductResponse product =
                productClient.getProductById(
                        orderDTO.getProductId()
                );

        double totalAmount =
                product.getPrice() * orderDTO.getQuantity();

        Order order = new Order();

        order.setUserId(orderDTO.getUserId());
        order.setProductId(orderDTO.getProductId());
        order.setQuantity(orderDTO.getQuantity());
        order.setTotalAmount(totalAmount);

        orderRepository.save(order);

        return "Order placed successfully";
    }
    public String fallbackPlaceOrder(
        OrderDTO orderDTO,
        Exception ex) {

    return "Product Service is currently unavailable. Please try again later.";
}
}