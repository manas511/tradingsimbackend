package com.example.trading.controller;

import com.example.trading.entity.WatchlistEntity;
import com.example.trading.repository.WatchlistRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/watchlist")
@CrossOrigin
public class WatchlistController {

    private final WatchlistRepository watchlistRepository;

    public WatchlistController(WatchlistRepository watchlistRepository) {
        this.watchlistRepository = watchlistRepository;
    }

    @PostMapping("/add")
    public WatchlistEntity add(
            @RequestParam String username,
            @RequestParam String symbol) {

        return watchlistRepository.save(
                new WatchlistEntity(username, symbol)
        );
    }

    @GetMapping("/{username}")
    public List<WatchlistEntity> get(@PathVariable String username) {
        return watchlistRepository.findByUsername(username);
    }
}
