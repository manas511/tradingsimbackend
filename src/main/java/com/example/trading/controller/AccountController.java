package com.example.trading.controller;

import com.example.trading.model.Account;
import com.example.trading.model.Trade;
import com.example.trading.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;   // ✅ THIS WAS MISSING

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public Account getAccount() {
        return accountService.getAccount();
    }

    @GetMapping("/trades")
    public List<Trade> getTradeHistory() {
        return accountService.getTrades();
    }
}
