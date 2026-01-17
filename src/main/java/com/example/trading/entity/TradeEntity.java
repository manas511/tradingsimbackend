package com.example.trading.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trades")
public class TradeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symbol;
    private int quantity;
    private double price;
    private String type;
    private double realizedPnl;
    private LocalDateTime time;

    // REQUIRED by JPA
    protected TradeEntity() {
    }

    // Optional constructor (keep it)
    public TradeEntity(
            String symbol,
            int quantity,
            double price,
            String type,
            double realizedPnl,
            LocalDateTime time
    ) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.type = type;
        this.realizedPnl = realizedPnl;
        this.time = time;
    }

    // 🔹 SETTERS (REQUIRED for @RequestBody)
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setRealizedPnl(double realizedPnl) {
        this.realizedPnl = realizedPnl;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    // 🔹 GETTERS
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

    public double getRealizedPnl() {
        return realizedPnl;
    }

    public LocalDateTime getTime() {
        return time;
    }
}
