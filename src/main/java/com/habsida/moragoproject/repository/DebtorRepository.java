package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Debtor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DebtorRepository extends JpaRepository<Debtor, Long> {
}
