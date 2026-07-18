
package com.example.banking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class AccountController {

    private final List<Map<String, Object>> transactions = List.of(
        Map.of("id", "T1001", "type", "DEBIT", "amount", 120.75, "description", "Grocery purchase", "date", "2026-06-18"),
        Map.of("id", "T1002", "type", "CREDIT", "amount", 2500.00, "description", "Salary deposit", "date", "2026-06-15"),
        Map.of("id", "T1003", "type", "DEBIT", "amount", 65.00, "description", "Internet bill", "date", "2026-06-14")
    );

    @GetMapping("/api/accounts")
    public Map<String, Object> getAccountSummary() {
        return Map.of(
            "accountId", "ACC123456",
            "owner", "Aarav Sharma",
            "balance", 12500.75,
            "currency", "USD",
            "status", "ACTIVE"
        );
    }

    @GetMapping("/api/accounts/{id}")
    public Map<String, Object> getAccountById(@PathVariable String id) {
        if ("ACC123456".equals(id)) {
            return Map.of(
                "accountId", id,
                "owner", "Aarav Sharma",
                "balance", 12500.75,
                "currency", "USD",
                "status", "ACTIVE"
            );
        }
        return Map.of("error", "Account not found");
    }

    @GetMapping("/api/accounts/transactions")
    public List<Map<String, Object>> getRecentTransactions() {
        return transactions;
    }
}
