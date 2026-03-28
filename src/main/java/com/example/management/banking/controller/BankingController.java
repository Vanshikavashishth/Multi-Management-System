package com.example.management.banking.controller;

import com.example.management.banking.service.BankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/banking")
@RequiredArgsConstructor
public class BankingController {
    private final BankingService bankingService;

    @PostMapping("/account")
    public String createAccount(@RequestParam Long customerId, @RequestParam String accNo, @RequestParam Double bal) {
        bankingService.createAccount(customerId, accNo, bal);
        return "Account created successfully.";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam Long accountId, @RequestParam Double amount) {
        bankingService.deposit(accountId, amount);
        return "Deposited $" + amount;
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam Long accountId, @RequestParam Double amount) {
        bankingService.withdraw(accountId, amount);
        return "Withdrew $" + amount;
    }

    @GetMapping("/balance/{accountId}")
    public String getBalance(@PathVariable Long accountId) {
        return "Current balance: $" + bankingService.calculateBalance(accountId);
    }
}
