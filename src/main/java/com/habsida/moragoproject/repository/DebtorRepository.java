package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Debtor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DebtorRepository extends JpaRepository<Debtor, Long> {
    @Query("SELECT e FROM Debtor e WHERE e.user = :userId ORDER BY e.createdAt DESC")
    Debtor findLastEntity(@Param("userId") Long userId);

    Page<Debtor> findAll(Pageable pageable);
}
