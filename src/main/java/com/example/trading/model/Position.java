package com.example.trading.model;

public class Position {

    private int quantity;
    private double avgPrice;

    public Position(int quantity, double price) {
        this.quantity = quantity;
        this.avgPrice = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAvgPrice() {
        return avgPrice;
    }

    public void add(int qty, double price) {
        double totalCost = (avgPrice * quantity) + (price * qty);
        quantity += qty;
        avgPrice = totalCost / quantity;
    }

    public void reduce(int qty) {
        if (qty > quantity) {
            throw new IllegalArgumentException("Not enough quantity");
        }
        quantity -= qty;
    }
}
