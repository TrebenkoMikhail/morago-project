package com.habsida.moragoproject.repository;


import com.habsida.moragoproject.models.entities.Deposits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DepositsRepository extends JpaRepository<Deposits, Long> {
    @Query("SELECT e FROM Deposits e WHERE e.user = :userId ORDER BY e.createdAt DESC")
    Deposits findLastEntity(@Param("userId") Long userId);
}
