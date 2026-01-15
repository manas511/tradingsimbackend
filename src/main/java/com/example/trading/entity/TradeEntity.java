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

    // ✅ REQUIRED by JPA
    protected TradeEntity() {
    }

    // ✅ REQUIRED by your AccountService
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

    // getters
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
