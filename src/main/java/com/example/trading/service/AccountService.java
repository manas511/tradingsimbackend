package com.example.trading.service;

import com.example.trading.entity.TradeEntity;
import com.example.trading.model.Position;
import com.example.trading.repository.TradeRepository;
import org.springframework.stereotype.Service;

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
            } else {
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
            positions.putIfAbsent(symbol, new Position());

            Position p = positions.get(symbol);

            if ("BUY".equals(trade.getType())) {
                double totalCost =
                        p.getAvgPrice() * p.getQuantity()
                                + trade.getPrice() * trade.getQuantity();

                int newQty = p.getQuantity() + trade.getQuantity();
                p.setQuantity(newQty);
                p.setAvgPrice(totalCost / newQty);
            } else {
                p.setQuantity(p.getQuantity() - trade.getQuantity());
            }
        }

        positions.entrySet().removeIf(e -> e.getValue().getQuantity() <= 0);
        return positions;
    }

    // =========================
    // TRADES
    // =========================
    public List<TradeEntity> getAllTrades() {
        return tradeRepository.findAll();
    }

    // =========================
    // BUY / SELL
    // =========================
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
        double realizedPnL = calculateRealizedPnL(symbol, quantity, price);

        tradeRepository.save(
                new TradeEntity(
                        symbol,
                        quantity,
                        price,
                        "SELL",
                        realizedPnL,
                        LocalDateTime.now()
                )
        );
    }

    // =========================
    // PnL
    // =========================
    public double getRealizedPnL() {
        return tradeRepository.findAll()
                .stream()
                .mapToDouble(TradeEntity::getRealizedPnl)
                .sum();
    }

    public double getUnrealizedPnL() {
        return 0.0; // calculated on frontend using live prices
    }

    private double calculateRealizedPnL(String symbol, int qty, double sellPrice) {
        Position p = getPositions().get(symbol);
        if (p == null) return 0.0;

        return (sellPrice - p.getAvgPrice()) * qty;
    }
}
