package com.example.trading.model;

import java.time.LocalDateTime;

public class Trade {

    private String symbol;
    private int quantity;
    private double price;
    private String type; // BUY or SELL
    private LocalDateTime time;

    public Trade(String symbol, int quantity, double price, String type) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
        this.time = LocalDateTime.now();
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getTime() {
        return time;
    }
}
