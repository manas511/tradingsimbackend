package com.example.trading.model;

public class Position {

    private int quantity;
    private double avgPrice;

    public Position() {
        this.quantity = 0;
        this.avgPrice = 0.0;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAvgPrice() {
        return avgPrice;
    }

    public void setAvgPrice(double avgPrice) {
        this.avgPrice = avgPrice;
    }
}
