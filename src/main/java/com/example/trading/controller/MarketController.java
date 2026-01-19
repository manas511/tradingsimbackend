package com.example.trading.controller;

import com.example.trading.service.MarketPriceService;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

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
    @GetMapping("/status")
    public Map<String, Object> getMarketStatus() {
        ZonedDateTime nowET = ZonedDateTime.now(ZoneId.of("America/New_York"));

        DayOfWeek day = nowET.getDayOfWeek();
        LocalTime time = nowET.toLocalTime();

        boolean isWeekday =
                day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY;

        LocalTime open = LocalTime.of(9, 30);
        LocalTime close = LocalTime.of(16, 0);

        boolean isOpen =
                isWeekday && !time.isBefore(open) && time.isBefore(close);

        Map<String, Object> response = new HashMap<>();
        response.put("market", "US");
        response.put("status", isOpen ? "OPEN" : "CLOSED");
        response.put("timeET", nowET.toString());

        return response;
    }

}
