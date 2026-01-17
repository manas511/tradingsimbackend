package com.example.trading.model;

import java.util.HashMap;
import java.util.Map;

public class Account {

    private static final double INITIAL_CASH = 10000.0;

    private double cash = INITIAL_CASH;
    private Map<String, Position> holdings = new HashMap<>();

    public double getCash() {
        return cash;
    }

    public double getInitialCash() {
        return INITIAL_CASH;
    }

    public Map<String, Position> getHoldings() {
        return holdings;
    }

    // These are OPTIONAL now (can be removed later)
    public void reset() {
        cash = INITIAL_CASH;
        holdings.clear();
    }
}
