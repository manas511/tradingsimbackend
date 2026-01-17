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
    // ACCOUNT SUMMARY
    // =========================
    @GetMapping
    public Map<String, Double> getAccountSummary() {

        Map<String, Double> prices = new HashMap<>();
        accountService.getPositions().keySet()
                .forEach(symbol ->
                        prices.put(symbol,
                                marketPriceService.getLivePrice(symbol)));

        double cash = accountService.getCash();
        double invested = accountService.getInvestedValue();
        double unrealized = accountService.getUnrealizedPnL(prices);
        double realized = accountService.getPnL();

        Map<String, Double> summary = new HashMap<>();
        summary.put("cash", cash);
        summary.put("invested", invested);
        summary.put("unrealizedPnL", unrealized);
        summary.put("realizedPnL", realized);
        summary.put("portfolioValue", cash + invested + unrealized);
        summary.put("totalPnL", realized + unrealized);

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
    // CURRENT POSITIONS
    // =========================
    @GetMapping("/positions")
    public Map<String, Position> getPositions() {
        return accountService.getPositions();
    }

    // =========================
    // UNREALIZED PnL (FIXED)
    // =========================
    @GetMapping("/unrealized")
    public double getUnrealizedPnL() {

        Map<String, Double> prices = new HashMap<>();
        accountService.getPositions().keySet()
                .forEach(symbol ->
                        prices.put(symbol,
                                marketPriceService.getLivePrice(symbol)));

        return accountService.getUnrealizedPnL(prices);
    }

    // =========================
    // DAILY SUMMARY
    // =========================
    @GetMapping("/daily-summary")
    public Map<String, Double> getDailySummary() {

        Map<String, Double> prices = new HashMap<>();
        accountService.getPositions().keySet()
                .forEach(symbol ->
                        prices.put(symbol,
                                marketPriceService.getLivePrice(symbol)));

        double realized = accountService.getTodayRealizedPnl();
        double unrealized = accountService.getUnrealizedPnL(prices);

        Map<String, Double> summary = new HashMap<>();
        summary.put("realizedPnL", realized);
        summary.put("unrealizedPnL", unrealized);
        summary.put("totalPnL", realized + unrealized);
        summary.put("tradeCountToday",
                (double) accountService.getTodayTradeCount());

        return summary;
    }
}
