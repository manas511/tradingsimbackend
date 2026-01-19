    package com.example.trading.controller;

    import com.example.trading.entity.TradeEntity;
    import com.example.trading.model.Position;
    import com.example.trading.service.AccountService;
    import com.example.trading.service.MarketPriceService;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;
    import java.util.Map;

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
        @GetMapping({"", "/summary"})
        public Map<String, Double> getAccountSummary() {

            double cash = accountService.getCash();
            double realizedPnL = accountService.getRealizedPnL();
            double unrealizedPnL = accountService.getUnrealizedPnL();
            double totalPnL = realizedPnL + unrealizedPnL;

            return Map.of(
                    "cash", cash,
                    "realizedPnL", realizedPnL,
                    "unrealizedPnL", unrealizedPnL,
                    "totalPnL", totalPnL
            );
        }

        // =========================
        // POSITIONS
        // =========================
        @GetMapping("/positions")
        public Map<String, Position> getPositions() {
            return accountService.getPositions();
        }

        // =========================
        // TRADE HISTORY
        // =========================
        @GetMapping("/trades")
        public List<TradeEntity> getTrades() {
            return accountService.getAllTrades();
        }

        // =========================
        // BUY (LIVE PRICE)
        // =========================
        @PostMapping("/buy")
        public void buy(@RequestParam String symbol,
                        @RequestParam int quantity) {

            double price = marketPriceService.getLivePrice(symbol);
            accountService.buy(symbol, quantity, price);
        }

        // =========================
        // SELL (LIVE PRICE)
        // =========================
        @PostMapping("/sell")
        public void sell(@RequestParam String symbol,
                         @RequestParam int quantity) {

            double price = marketPriceService.getLivePrice(symbol);
            accountService.sell(symbol, quantity, price);
        }

        // =========================
        // LIVE MARKET PRICES
        // =========================
        @GetMapping("/price")
        public Map<String, Double> getPrice(@RequestParam String symbol) {
            double price = marketPriceService.getLivePrice(symbol);
            return Map.of("price", price);
        }



    }
