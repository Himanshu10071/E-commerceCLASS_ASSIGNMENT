package com.example.class_assignment.controller;

import com.example.class_assignment.dto.PaymentRequest;
import com.example.class_assignment.model.Payment;
import com.example.class_assignment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Payment makePayment(@RequestBody PaymentRequest req) {
        return service.initiatePayment(req.orderId, req.amount);
    }
}
