package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Coin;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CoinRepository extends JpaRepository<Coin, Long> {
    @Query("SELECT e FROM Coin e ORDER BY e.createdAt DESC")
    Coin findLastEntity();

    PageDto<Coin> findAll(Pageable pageable);
}
