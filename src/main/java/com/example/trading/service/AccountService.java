package com.example.trading.service;

import com.example.trading.entity.TradeEntity;
import com.example.trading.model.Account;
import com.example.trading.model.Position;
import com.example.trading.repository.TradeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class AccountService {

    private final Account account = new Account();
    private final TradeRepository tradeRepository;

    public AccountService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    public Account getAccount() {
        return account;
    }

    public double getCash() {
        return account.getCash();
    }

    public double getInvestedValue() {
        return account.getHoldings().values().stream()
                .mapToDouble(p -> p.getAvgPrice() * p.getQuantity())
                .sum();
    }

    public double getPortfolioValue() {
        return getCash() + getInvestedValue();
    }

    public double getPnL() {
        return getPortfolioValue() - account.getInitialCash();
    }

    public double getUnrealizedPnL(Map<String, Double> prices) {
        return account.getHoldings().entrySet().stream()
                .mapToDouble(entry -> {
                    Position p = entry.getValue();
                    double current =
                            prices.getOrDefault(entry.getKey(), p.getAvgPrice());
                    return (current - p.getAvgPrice()) * p.getQuantity();
                })
                .sum();
    }

    public List<TradeEntity> getAllTrades() {
        return tradeRepository.findAll();
    }

    public double getTodayRealizedPnl() {
        LocalDate today = LocalDate.now();

        return tradeRepository.findAll().stream()
                .filter(t -> t.getTime().toLocalDate().equals(today))
                .mapToDouble(TradeEntity::getRealizedPnl)
                .sum();
    }

    public int getTodayTradeCount() {
        LocalDate today = LocalDate.now();

        return (int) tradeRepository.findAll().stream()
                .filter(t -> t.getTime().toLocalDate().equals(today))
                .count();
    }
    public void buy(String symbol, int quantity, double price) {
        account.buy(symbol, quantity, price);

        tradeRepository.save(
                new TradeEntity(
                        symbol,
                        quantity,
                        price,
                        "BUY",
                        0.0,
                        LocalDateTime.now()
                )
        );
    }

    public void sell(String symbol, int quantity, double price) {
        double realizedPnl = account.sell(symbol, quantity, price);

        tradeRepository.save(
                new TradeEntity(
                        symbol,
                        quantity,
                        price,
                        "SELL",
                        realizedPnl,
                        LocalDateTime.now()
                )
        );
    }

    public double getRealizedPnL() {
        return tradeRepository.findAll().stream()
                .mapToDouble(TradeEntity::getRealizedPnl)
                .sum();
    }


}
