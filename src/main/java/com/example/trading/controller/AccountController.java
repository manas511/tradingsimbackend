package com.example.trading.controller;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

import com.example.trading.entity.TradeEntity;
import com.example.trading.model.Account;
import com.example.trading.model.Position;
import com.example.trading.service.AccountService;
import com.example.trading.service.MarketPriceService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    // BASIC ACCOUNT INFO
    // =========================
    @GetMapping
    public Account getAccount() {
        return accountService.getAccount();
    }

    // =========================
    // TRADE HISTORY (DB)
    // =========================
    @GetMapping("/trades")
    public List<TradeEntity> getTradeHistory() {
        return accountService.getAllTrades();
    }

    // =========================
    // ACCOUNT SUMMARY
    // =========================
    @GetMapping("/summary")
    public Map<String, Double> getAccountSummary() {
        Map<String, Double> summary = new HashMap<>();
        summary.put("cash", accountService.getCash());
        summary.put("invested", accountService.getInvestedValue());
        summary.put("portfolioValue", accountService.getPortfolioValue());
        summary.put("pnl", accountService.getPnL());
        return summary;
    }

    // =========================
    // CURRENT POSITIONS
    // =========================
    @GetMapping("/positions")
    public Map<String, Position> getPositions() {
        return accountService.getAccount().getHoldings();
    }

    // =========================
    // UNREALIZED PnL
    // =========================
    @GetMapping("/unrealized")
    public Map<String, Double> getUnrealizedPnL() {
        Map<String, Double> prices = new HashMap<>();

        accountService.getAccount()
                .getHoldings()
                .keySet()
                .forEach(symbol ->
                        prices.put(symbol,
                                marketPriceService.getLivePrice(symbol)));

        Map<String, Double> result = new HashMap<>();
        result.put("unrealizedPnL",
                accountService.getUnrealizedPnL(prices));

        return result;
    }

    // =========================
    // DAILY SUMMARY
    // =========================
    @GetMapping("/daily-summary")
    public Map<String, Double> getDailySummary() {
        Map<String, Double> prices = new HashMap<>();

        accountService.getAccount()
                .getHoldings()
                .keySet()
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
