package com.example.trading.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MarketPriceServiceImpl implements MarketPriceService {

    private static final Map<String, Double> MOCK_PRICES = new HashMap<>();

    static {
        MOCK_PRICES.put("AAPL", 266.84);
        MOCK_PRICES.put("MSFT", 403.47);
        MOCK_PRICES.put("TSLA", 217.92);
        MOCK_PRICES.put("AMZN", 178.35);
        MOCK_PRICES.put("JPM", 172.10);
        MOCK_PRICES.put("BAC", 33.80);
        MOCK_PRICES.put("NVDA", 612.45);
    }


    @Override
    public double getLivePrice(String symbol) {
        return MOCK_PRICES.getOrDefault(symbol.toUpperCase(), 100.0);
    }

    @Override
    public Map<String, Double> getAllPrices() {
        return MOCK_PRICES;
    }
}
