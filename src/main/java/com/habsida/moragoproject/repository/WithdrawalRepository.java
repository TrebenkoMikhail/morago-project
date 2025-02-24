package com.habsida.moragoproject.repository;


import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.Withdrawal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WithdrawalRepository extends JpaRepository<Withdrawal, Long> {
    @Query("SELECT e FROM Deposit e WHERE e.user = :user")
    List<Withdrawal> findByUser(@Param("user") User user);
}
