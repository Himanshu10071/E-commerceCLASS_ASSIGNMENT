package com.example.class_assignment.webhook;

import com.example.class_assignment.dto.PaymentWebhookRequest;
import com.example.class_assignment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/payment")
public class PaymentWebhookController {

    private final PaymentService service;

    public PaymentWebhookController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public void handleWebhook(@RequestBody PaymentWebhookRequest req) {
        if ("SUCCESS".equals(req.status)) {
            service.finalizePayment(req.orderId);
        }
    }
}
