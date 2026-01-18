package com.example.trading.controller;

import com.example.trading.service.MarketPriceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/market")
@CrossOrigin(origins = "*")
public class MarketController {

    private final MarketPriceService marketPriceService;

    public MarketController(MarketPriceService marketPriceService) {
        this.marketPriceService = marketPriceService;
    }

    @GetMapping("/price")
    public double getLivePrice(@RequestParam String symbol) {
        return marketPriceService.getLivePrice(symbol);
    }
}
