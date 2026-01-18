package com.example.trading.controller;

import com.example.trading.model.Position;
import com.example.trading.service.AccountService;
import com.example.trading.service.MarketPriceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
    public ResponseEntity<?> buyStock(
            @RequestParam String symbol,
            @RequestParam int quantity) {

        double price = marketPriceService.getLivePrice(symbol);
        accountService.buy(symbol, quantity, price);
        return ResponseEntity.ok("Bought successfully");
    }


    @PostMapping("/sell")
    public ResponseEntity<?> sellStock(
            @RequestParam String symbol,
            @RequestParam int quantity) {

        double price = marketPriceService.getLivePrice(symbol);
        accountService.sell(symbol, quantity, price);
        return ResponseEntity.ok("Sold successfully");
    }


    @GetMapping("/positions")
    public Map<String, Position> positions() {
        return accountService.getPositions();
    }


    @GetMapping("/unrealized")
    public double unrealizedPnL() {
        return accountService.getUnrealizedPnL();
    }
}
