package com.example.trading.service;

import com.example.trading.entity.TradeEntity;
import com.example.trading.model.Position;
import com.example.trading.repository.TradeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccountService {

    private static final double INITIAL_CASH = 10000.0;

    private final TradeRepository tradeRepository;

    public AccountService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    // =========================
    // CASH
    // =========================
    public double getCash() {
        double cash = INITIAL_CASH;

        for (TradeEntity trade : tradeRepository.findAll()) {
            double value = trade.getPrice() * trade.getQuantity();

            if ("BUY".equals(trade.getType())) {
                cash -= value;
            } else if ("SELL".equals(trade.getType())) {
                cash += value;
            }
        }
        return cash;
    }

    // =========================
    // POSITIONS
    // =========================
    public Map<String, Position> getPositions() {
        Map<String, Position> positions = new HashMap<>();

        for (TradeEntity trade : tradeRepository.findAll()) {
            String symbol = trade.getSymbol();
            int qty = trade.getQuantity();
            double price = trade.getPrice();

            positions.putIfAbsent(symbol, new Position());
            Position p = positions.get(symbol);

            if ("BUY".equals(trade.getType())) {
                double totalCost =
                        p.getAvgPrice() * p.getQuantity() + price * qty;
                int newQty = p.getQuantity() + qty;

                p.setQuantity(newQty);
                p.setAvgPrice(totalCost / newQty);

            } else if ("SELL".equals(trade.getType())) {
                p.setQuantity(p.getQuantity() - qty);
            }
        }

        positions.entrySet().removeIf(e -> e.getValue().getQuantity() <= 0);
        return positions;
    }

    // =========================
    // PORTFOLIO METRICS
    // =========================
    public double getInvestedValue() {
        return getPositions().values().stream()
                .mapToDouble(p -> p.getAvgPrice() * p.getQuantity())
                .sum();
    }

    public double getPortfolioValue() {
        return getCash() + getInvestedValue();
    }

    public double getPnL() {
        return getPortfolioValue() - INITIAL_CASH;
    }

    // =========================
    // REALIZED PNL
    // =========================
    public double getRealizedPnL() {
        return tradeRepository.findAll().stream()
                .mapToDouble(TradeEntity::getRealizedPnl)
                .sum();
    }
    // =========================
// UNREALIZED PNL
// =========================
    public double getUnrealizedPnL(Map<String, Double> livePrices) {
        double unrealizedPnL = 0.0;

        Map<String, Position> positions = getPositions();

        for (Map.Entry<String, Position> entry : positions.entrySet()) {
            String symbol = entry.getKey();
            Position position = entry.getValue();

            Double livePrice = livePrices.get(symbol);
            if (livePrice == null) continue;

            unrealizedPnL +=
                    (livePrice - position.getAvgPrice())
                            * position.getQuantity();
        }

        return unrealizedPnL;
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

    // =========================
    // TRADES
    // =========================
    public List<TradeEntity> getAllTrades() {
        return tradeRepository.findAll();
    }

    public void buy(String symbol, int quantity, double price) {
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
        double realizedPnl = calculateRealizedPnL(symbol, quantity, price);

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

    private double calculateRealizedPnL(String symbol, int qty, double sellPrice) {
        Position p = getPositions().get(symbol);
        if (p == null) return 0.0;
        return (sellPrice - p.getAvgPrice()) * qty;
    }
}
