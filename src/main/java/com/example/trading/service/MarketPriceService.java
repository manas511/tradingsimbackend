package com.example.trading.service;

import java.util.Map;

public interface MarketPriceService {

    double getLivePrice(String symbol);

    Map<String, Double> getAllPrices();
}
