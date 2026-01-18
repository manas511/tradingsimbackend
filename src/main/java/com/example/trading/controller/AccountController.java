package com.example.trading.controller;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import com.example.trading.entity.TradeEntity;
import com.example.trading.model.Position;
import com.example.trading.service.AccountService;
import com.example.trading.service.MarketPriceService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
@CrossOrigin(origins = "*")
public class AccountController {

    private final AccountService accountService;
    private final MarketPriceService marketPriceService;

    public AccountController(AccountService accountService,
                             MarketPriceService marketPriceService) {
        this.accountService = accountService;
        this.marketPriceService = marketPriceService;
    }

    // =========================
    // ACCOUNT SUMMARY (FIXED)
    // =========================
    @GetMapping({"","/summary"})
    public Map<String, Double> getAccountSummary() {

        Map<String, Double> prices = new HashMap<>();
        accountService.getPositions().keySet()
                .forEach(symbol ->
                        prices.put(symbol,
                                marketPriceService.getLivePrice(symbol)));

        double cash = accountService.getCash();
        double invested = accountService.getInvestedValue();
        double unrealizedPnL = accountService.getUnrealizedPnL(prices);
        double realizedPnL = accountService.getRealizedPnL();

        Map<String, Double> summary = new HashMap<>();
        summary.put("cash", cash);
        summary.put("invested", invested);
        summary.put("unrealizedPnL", unrealizedPnL);
        summary.put("realizedPnL", realizedPnL);
        summary.put("portfolioValue", cash + invested + unrealizedPnL);
        summary.put("pnl", realizedPnL + unrealizedPnL);

        return summary;
    }

    // =========================
    // TRADE HISTORY
    // =========================
    @GetMapping("/trades")
    public List<TradeEntity> getTradeHistory() {
        return accountService.getAllTrades();
    }

    // =========================
    // POSITIONS
    // =========================
    @GetMapping("/positions")
    public Map<String, Position> getPositions() {
        return accountService.getPositions();
    }
}
