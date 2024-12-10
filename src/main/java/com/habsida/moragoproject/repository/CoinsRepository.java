package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Coins;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CoinsRepository extends JpaRepository<Coins, Long> {
    @Query("SELECT e FROM Coins e WHERE e.id = (SELECT MAX(c.id) FROM Coins c)")
    Coins findLastEntity();
}
