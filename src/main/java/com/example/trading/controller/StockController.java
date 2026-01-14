package com.example.trading.controller;

import com.example.trading.service.AccountService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class StockController {

    private static final String API_KEY = "YOUR_API_KEY_HERE";
    private final RestTemplate restTemplate = new RestTemplate();
    private final AccountService accountService;

    public StockController(AccountService accountService) {
        this.accountService = accountService;
    }

    // ✅ Buy stock
    @PostMapping("/buy")
    public String buyStock(
            @RequestParam String symbol,
            @RequestParam int quantity
    ) {
        double price = getLivePrice(symbol);
        accountService.buy(symbol, quantity, price);
        return "Bought " + quantity + " shares of " + symbol + " at $" + price;
    }

    // ✅ Sell stock
    @PostMapping("/sell")
    public String sellStock(
            @RequestParam String symbol,
            @RequestParam int quantity
    ) {
        double price = getLivePrice(symbol);
        accountService.sell(symbol, quantity, price);
        return "Sold " + quantity + " shares of " + symbol + " at $" + price;
    }

    // 🔒 Internal: fetch live price
    private double getLivePrice(String symbol) {
        String url =
                "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol="
                        + symbol + "&apikey=" + API_KEY;

        Map response = restTemplate.getForObject(url, Map.class);
        Map quote = (Map) response.get("Global Quote");
        return Double.parseDouble((String) quote.get("05. price"));
    }
}
