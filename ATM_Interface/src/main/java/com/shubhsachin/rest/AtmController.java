package com.shubhsachin.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shubhsachin.entity.Account;
import com.shubhsachin.service.AccountService;

@RestController
@RequestMapping("/api/atm")
public class AtmController {

    private final AccountService service;

    public AtmController(AccountService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public Account login(@RequestParam String userId, @RequestParam String pin) {
        Account account = service.authenticate(userId, pin);
        if (account == null) {
            throw new RuntimeException("Invalid credentials");
        }
        return account;
    }

    @GetMapping("/history")
    public List<String> history(@RequestParam String userId) {
        Account account = service.authenticate(userId, "");
        return account.getTransactions();
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String userId, @RequestParam double amount) {
        Account account = service.authenticate(userId, "");
        return service.deposit(account, amount);
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String userId, @RequestParam double amount) {
        Account account = service.authenticate(userId, "");
        return service.withdraw(account, amount);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String from,
                           @RequestParam String to,
                           @RequestParam double amount) {
        return service.transfer(service.authenticate(from, ""),
                                service.authenticate(to, ""),
                                amount);
    }
}