package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Deposit;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.enums.EDepositStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DepositRepository extends JpaRepository<Deposit, Long> {
    @Query("SELECT e FROM Deposit e WHERE e.user = :userId ORDER BY e.createdAt DESC")
    Deposit findLastEntity(@Param("userId") Long userId);

    Page<Deposit> findAll(Pageable pageable);

    Page<Deposit> findByUser(User user, Pageable pageable);
}
