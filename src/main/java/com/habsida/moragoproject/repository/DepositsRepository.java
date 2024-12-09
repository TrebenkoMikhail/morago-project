package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Deposits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepositsRepository extends JpaRepository<Deposits, Long> {
}
