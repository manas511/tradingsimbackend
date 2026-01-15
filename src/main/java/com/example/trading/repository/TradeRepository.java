package com.example.trading.repository;

import com.example.trading.entity.TradeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TradeRepository extends JpaRepository<TradeEntity, Long> {

    List<TradeEntity> findByTimeBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}
