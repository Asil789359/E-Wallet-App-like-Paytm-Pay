package com.example.ewallet.transaction.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @GetMapping("/ping")
    public Map<String, Object> ping() {
        return Map.of(
                "service", "transaction-service",
                "status", "ok"
        );
    }
}

