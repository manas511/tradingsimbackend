package com.example.trading.dto;

public class AccountSummary {

    private double cash;
    private double invested;
    private double portfolioValue;
    private double pnl;

    public AccountSummary(double cash, double invested, double portfolioValue, double pnl) {
        this.cash = cash;
        this.invested = invested;
        this.portfolioValue = portfolioValue;
        this.pnl = pnl;
    }

    public double getCash() {
        return cash;
    }

    public double getInvested() {
        return invested;
    }

    public double getPortfolioValue() {
        return portfolioValue;
    }

    public double getPnl() {
        return pnl;
    }
}
