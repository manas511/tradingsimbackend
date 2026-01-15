package com.example.trading.service;
import com.example.trading.model.Trade;
import java.util.ArrayList;
import java.util.List;

import com.example.trading.model.Account;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final Account account;
    private final List<Trade> trades = new ArrayList<>();

    public AccountService() {
        this.account = new Account(); // SINGLE account created ONCE
    }

    public Account getAccount() {
        return account;
    }

    public void buy(String symbol, int quantity, double price) {
        account.buy(symbol, quantity, price);
        trades.add(new Trade(symbol, quantity, price, "BUY"));
    }


    public void sell(String symbol, int quantity, double price) {
        account.sell(symbol, quantity, price);
        trades.add(new Trade(symbol, quantity, price, "SELL"));
    }
    public List<Trade> getTrades() {
        return trades;
    }



}
