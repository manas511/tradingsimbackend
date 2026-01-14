package com.example.trading.service;

import com.example.trading.model.Account;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final Account account;

    public AccountService() {
        this.account = new Account(); // SINGLE account created ONCE
    }

    public Account getAccount() {
        return account;
    }

    public void buy(String symbol, int quantity, double price) {
        account.buy(symbol, quantity, price);
    }

    public void sell(String symbol, int quantity, double price) {
        account.sell(symbol, quantity, price);
    }

}
