package com.example.trading.controller;

import com.example.trading.service.AccountService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/pnl")
@CrossOrigin
public class PnlController {

    private final AccountService accountService;

    public PnlController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public Map<String, Double> getPnl() {
        return Map.of(
                "realized", accountService.getRealizedPnL()
        );
    }
}
