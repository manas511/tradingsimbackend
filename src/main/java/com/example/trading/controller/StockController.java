package com.example.trading.controller;

import com.example.trading.service.AccountService;
import com.example.trading.service.MarketPriceService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/trade")
@CrossOrigin
public class StockController {

    private final AccountService accountService;
    private final MarketPriceService marketPriceService;

    public StockController(
            AccountService accountService,
            MarketPriceService marketPriceService
    ) {
        this.accountService = accountService;
        this.marketPriceService = marketPriceService;
    }

    @PostMapping("/buy")
    public String buy(
            @RequestParam String symbol,
            @RequestParam int quantity
    ) {
        double price = marketPriceService.getLivePrice(symbol);
        accountService.buy(symbol, quantity, price);
        return "BUY OK";
    }

    @PostMapping("/sell")
    public String sell(
            @RequestParam String symbol,
            @RequestParam int quantity
    ) {
        double price = marketPriceService.getLivePrice(symbol);
        accountService.sell(symbol, quantity, price);
        return "SELL OK";
    }
}
