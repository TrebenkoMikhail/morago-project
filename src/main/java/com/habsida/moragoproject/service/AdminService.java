package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Withdrawal;
import com.habsida.moragoproject.models.enums.EWithdrawalStatus;
import com.habsida.moragoproject.repository.WithdrawalRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final WithdrawalRepository withdrawalRepository;

    @Transactional
    public Withdrawal rejectedWithdrawal(Long withdrawalId) {
        Withdrawal withdrawal = withdrawalRepository.findById(withdrawalId).orElseThrow(() -> new IllegalStateException("Withdrawal request not found!"));

        if (withdrawal.getEWithdrawalStatus() != EWithdrawalStatus.WAITING) {
            throw new IllegalStateException("Withdrawal is not waiting status!.");
        }

        withdrawal.setEWithdrawalStatus(EWithdrawalStatus.REJECTED);
        return withdrawalRepository.save(withdrawal);
    }
    @Transactional
    public Withdrawal approvedWithdrawal(Long withdrawalId) {
        Withdrawal withdrawal = withdrawalRepository.findById(withdrawalId).orElseThrow(() -> new IllegalStateException("Withdrawal request not found!"));

        if (withdrawal.getEWithdrawalStatus() != EWithdrawalStatus.WAITING) {
            throw new IllegalStateException("Withdrawal is not waiting status!.");
        }

        withdrawal.setEWithdrawalStatus(EWithdrawalStatus.APPROVED);
        return withdrawalRepository.save(withdrawal);
    }
}
