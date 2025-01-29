package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Debtor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DebtorRepository extends JpaRepository<Debtor, Long> {

    Page<Debtor> findAll(Pageable pageable);
}
