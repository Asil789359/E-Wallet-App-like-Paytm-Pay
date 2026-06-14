package com.example.ewallet.payment.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @GetMapping("/ping")
    public Map<String, Object> ping() {
        return Map.of(
                "service", "payment-service",
                "status", "ok"
        );
    }
}

