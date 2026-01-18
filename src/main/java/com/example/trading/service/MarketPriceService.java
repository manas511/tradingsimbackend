package com.example.trading.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class MarketPriceService {

    private final Map<String, Double> prices = new HashMap<>();
    private final Random random = new Random();

    public MarketPriceService() {
        // Initial demo prices
        prices.put("AAPL", 255.00);
        prices.put("TSLA", 220.00);
        prices.put("MSFT", 410.00);
        prices.put("GOOGL", 140.00);
        prices.put("AMZN", 165.00);
    }

    public double getLivePrice(String symbol) {
        prices.putIfAbsent(symbol, 100.0);

        double current = prices.get(symbol);

        // Simulate small price movement (-1% to +1%)
        double changePercent = (random.nextDouble() - 0.5) / 50;
        double newPrice = current * (1 + changePercent);

        prices.put(symbol, round(newPrice));
        return prices.get(symbol);
    }

    public Map<String, Double> getAllPrices() {
        Map<String, Double> livePrices = new HashMap<>();

        for (String symbol : prices.keySet()) {
            livePrices.put(symbol, getLivePrice(symbol));
        }
        return livePrices;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
