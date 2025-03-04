package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.Withdrawal;
import com.habsida.moragoproject.models.enums.EDepositStatus;
import com.habsida.moragoproject.models.enums.EWithdrawalStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WithdrawalRepository extends JpaRepository<Withdrawal, Long> {

    Page<Withdrawal> findByUser(User user, Pageable pageable);

    @Query("SELECT COUNT(e) > 0 FROM Withdrawal e WHERE e.user = :user AND e.eWithdrawalStatus = :status")
    boolean existsByUserAndStatus(@Param("user") User user, @Param("status") EWithdrawalStatus status);
}
