package com.example.trading.repository;

import com.example.trading.model.Position;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PositionRepository extends JpaRepository<Position, Long> {
    Optional<Position> findBySymbol(String symbol);
}
