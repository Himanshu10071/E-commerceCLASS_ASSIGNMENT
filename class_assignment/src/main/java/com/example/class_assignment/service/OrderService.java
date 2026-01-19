package com.example.class_assignment.service;

import com.example.class_assignment.model.*;
import com.example.class_assignment.repository.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class OrderService {

    private final CartRepository cartRepo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;

    public OrderService(
            CartRepository cartRepo,
            ProductRepository productRepo,
            OrderRepository orderRepo,
            OrderItemRepository orderItemRepo
    ) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
    }

    public Order placeOrder(String userId) {
        List<CartItem> items = cartRepo.findAllByUserId(userId);
        double totalCost = 0;

        Order newOrder = new Order();
        newOrder.setUserId(userId);
        newOrder.setStatus("CREATED");
        newOrder.setCreatedAt(Instant.now());
        newOrder = orderRepo.save(newOrder);

        for (CartItem item : items) {
            Product prod = productRepo.findById(item.getProductId()).orElseThrow();

            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(newOrder.getId());
            orderItem.setProductId(prod.getId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(prod.getPrice());
            orderItemRepo.save(orderItem);

            totalCost += prod.getPrice() * item.getQuantity();

            prod.setStock(prod.getStock() - item.getQuantity());
            productRepo.save(prod);
        }

        newOrder.setTotalAmount(totalCost);
        orderRepo.save(newOrder);

        cartRepo.removeByUserId(userId);
        return newOrder;
    }

    public Order fetchOrder(String orderId) {
        return orderRepo.findById(orderId).orElseThrow();
    }
}
