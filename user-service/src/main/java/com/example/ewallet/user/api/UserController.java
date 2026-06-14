package com.example.ewallet.user.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/ping")
    public Map<String, Object> ping() {
        return Map.of(
                "service", "user-service",
                "status", "ok"
        );
    }
}

