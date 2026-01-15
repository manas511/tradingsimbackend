package com.example.trading.model;

import java.util.HashMap;
import java.util.Map;

public class Account {

    private double cash = 10_000;   // starting balance
    private final double initialCash = 10_000;

    // IMPORTANT: Position instead of Integer
    private Map<String, Position> holdings = new HashMap<>();

    public double getCash() {
        return cash;
    }

    public double getInitialCash() {
        return initialCash;
    }

    public Map<String, Position> getHoldings() {
        return holdings;
    }

    public void buy(String symbol, int quantity, double price) {
        double cost = quantity * price;
        if (cash < cost) {
            throw new RuntimeException("Not enough balance");
        }

        cash -= cost;

        holdings.compute(symbol, (k, pos) -> {
            if (pos == null) {
                return new Position(quantity, price);
            } else {
                pos.add(quantity, price);
                return pos;
            }
        });
    }

    public double sell(String symbol, int quantity, double price) {
        Position position = holdings.get(symbol);

        if (position == null || position.getQuantity() < quantity) {
            throw new RuntimeException("Not enough shares");
        }

        double avgPrice = position.getAvgPrice();
        double realizedPnl = (price - avgPrice) * quantity;

        position.reduce(quantity);
        cash += price * quantity;

        if (position.getQuantity() == 0) {
            holdings.remove(symbol);
        }

        return realizedPnl;
    }
}
