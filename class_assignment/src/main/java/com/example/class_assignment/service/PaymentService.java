package com.example.class_assignment.service;

import com.example.class_assignment.model.Order;
import com.example.class_assignment.model.Payment;
import com.example.class_assignment.repository.OrderRepository;
import com.example.class_assignment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final OrderRepository orderRepo;

    public PaymentService(PaymentRepository paymentRepo, OrderRepository orderRepo) {
        this.paymentRepo = paymentRepo;
        this.orderRepo = orderRepo;
    }

    public Payment initiatePayment(String orderId, Double amount) {
        Payment pay = new Payment();
        pay.setOrderId(orderId);
        pay.setAmount(amount);
        pay.setStatus("PENDING");
        pay.setPaymentId("pay_" + UUID.randomUUID());
        pay.setCreatedAt(Instant.now());
        return paymentRepo.save(pay);
    }

    public void finalizePayment(String orderId) {
        Payment pay = paymentRepo.getByOrderId(orderId);
        pay.setStatus("SUCCESS");
        paymentRepo.save(pay);

        Order order = orderRepo.findById(orderId).orElseThrow();
        order.setStatus("PAID");
        orderRepo.save(order);
    }
}
