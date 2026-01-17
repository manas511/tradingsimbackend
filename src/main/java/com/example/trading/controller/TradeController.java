package com.example.trading.controller;

import com.example.trading.entity.TradeEntity;
import com.example.trading.repository.TradeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class TradeController {

    private final TradeRepository tradeRepository;

    public TradeController(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    @GetMapping("/trades")
    public List<TradeEntity> getAllTrades() {
        return tradeRepository.findAll();
    }

    @PostMapping("/trades")
    public TradeEntity placeTrade(@RequestBody TradeEntity trade) {

        double marketPrice = getMarketPrice(trade.getSymbol());

        trade.setPrice(marketPrice);
        trade.setRealizedPnl(0.0);
        trade.setTime(LocalDateTime.now());

        return tradeRepository.save(trade);
    }


    // Temporary price logic
    private double getMarketPrice(String symbol) {
        return switch (symbol.toUpperCase()) {
            case "AAPL" -> 175.0;
            case "MSFT" -> 410.0;
            case "GOOGL" -> 145.0;
            default -> 100.0;
        };
    }
}
