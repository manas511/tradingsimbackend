package com.example.trading.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;

@Service
public class MarketPriceService {

    private final Map<String, Double> mockPrices = Map.of(
            "AAPL", 180.0,
            "MSFT", 410.0,
            "GOOG", 150.0,
            "TSLA", 250.0
    );

    public double getLivePrice(String symbol) {
        return mockPrices.getOrDefault(symbol, 100.0)
                + new Random().nextDouble() * 5;
    }
}
