package com.example.ewallet.wallet.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    @GetMapping("/ping")
    public Map<String, Object> ping() {
        return Map.of(
                "service", "wallet-service",
                "status", "ok"
        );
    }
}

