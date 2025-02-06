package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Deposits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface DepositsRepository extends JpaRepository<Deposits, Long> {
    List<Deposits> findByUserId(Long userId);
}
