package com.example.class_assignment.controller;

import com.example.class_assignment.dto.CreateOrderRequest;
import com.example.class_assignment.model.Order;
import com.example.class_assignment.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody CreateOrderRequest req) {
        return service.placeOrder(req.userId);
    }

    @GetMapping("/{orderId}")
    public Order getOrder(@PathVariable String orderId) {
        return service.fetchOrder(orderId);
    }
}
