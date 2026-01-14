package com.example.trading.model;

import java.util.HashMap;
import java.util.Map;

public class Account {

    private double cash = 100_000; // starting balance
    private Map<String, Integer> holdings = new HashMap<>();

    public double getCash() {
        return cash;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public void buy(String symbol, int quantity, double price) {
        double cost = quantity * price;
        if (cash < cost) {
            throw new RuntimeException("Not enough balance");
        }
        cash -= cost;
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
    }

    public void sell(String symbol, int quantity, double price) {
        int owned = holdings.getOrDefault(symbol, 0);

        if (owned < quantity) {
            throw new RuntimeException("Not enough shares");
        }

        cash += quantity * price;
        int remaining = owned - quantity;

        if (remaining == 0) {
            holdings.remove(symbol);   // ✅ FIX
        } else {
            holdings.put(symbol, remaining);
        }
    }
}

