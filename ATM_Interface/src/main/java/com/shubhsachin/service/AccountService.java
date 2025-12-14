package com.shubhsachin.service;

import org.springframework.stereotype.Service;

import com.shubhsachin.entity.Account;
import com.shubhsachin.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AccountService {
	private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account authenticate(String userId, String pin) {
        Account account = repo.findByUserId(userId);
        if (account != null && account.getPin().equals(pin)) {
            return account;
        }
        return null;
    }

    public String deposit(Account account, double amount) {
        account.setBalance(account.getBalance() + amount);
        String tx = "Deposit: " + amount;
        account.getTransactions().add(tx);
        return tx;
    }

    public String withdraw(Account account, double amount) {
        if (amount > account.getBalance()) {
            return "Insufficient funds";
        }
        account.setBalance(account.getBalance() - amount);
        String tx = "Withdraw: " + amount;
        account.getTransactions().add(tx);
        return tx;
    }

    public String transfer(Account from, Account to, double amount) {
        if (amount > from.getBalance()) {
            return "Insufficient funds";
        }
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        String tx1 = "Transfer to " + to.getUserId() + ": " + amount;
        String tx2 = "Transfer from " + from.getUserId() + ": " + amount;
        from.getTransactions().add(tx1);
        to.getTransactions().add(tx2);
        return tx1;
    }

}
