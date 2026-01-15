package com.example.trading.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trades")
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ✅ Required for JPA

    private String symbol;

    private int quantity;

    private double price;

    private String type; // BUY or SELL

    private LocalDateTime time;

    private double realizedPnl;

    // ✅ REQUIRED by JPA (DO NOT REMOVE)
    public Trade() {
    }

    // ✅ Constructor for BUY trades
    public Trade(String symbol, int quantity, double price, String type) {
        this(symbol, quantity, price, type, 0.0);
    }

    // ✅ Constructor for SELL trades (with realized PnL)
    public Trade(String symbol, int quantity, double price, String type, double realizedPnl) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
        this.realizedPnl = realizedPnl;
        this.time = LocalDateTime.now();
    }

    // ---------------- GETTERS ----------------

    public Long getId() {
        return id;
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

    public double getRealizedPnl() {
        return realizedPnl;
    }
}
