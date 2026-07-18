package com.example.banking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class AccountController {

    @GetMapping("/api/accounts")
    public Map<String, Object> getAccountSummary() {
        return Map.of(
            "accountId", "ACC123456",
            "balance", 12500.75,
            "status", "ACTIVE"
        );
    }
}
