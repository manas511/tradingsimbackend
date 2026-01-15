package com.example.trading.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "watchlist")
public class WatchlistEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String symbol;

    public WatchlistEntity() {}

    public WatchlistEntity(String username, String symbol) {
        this.username = username;
        this.symbol = symbol;
    }

    // getters & setters
}
