package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.Withdrawal;
import com.habsida.moragoproject.models.enums.EWithdrawalStatus;
import com.habsida.moragoproject.repository.UserRepository;
import com.habsida.moragoproject.repository.WithdrawalRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final WithdrawalRepository withdrawalRepository;
    private final UserService userService;
    private final UserRepository userRepository;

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
    public Withdrawal approvedWithdrawal(Long withdrawalId, String adminUsername) {
        Withdrawal withdrawal = withdrawalRepository.findById(withdrawalId)
                .orElseThrow(() -> new IllegalStateException("Withdrawal request not found!"));

        if (withdrawal.getEWithdrawalStatus() != EWithdrawalStatus.WAITING) {
            throw new IllegalStateException("Withdrawal is not in WAITING status!");
        }

        User user = withdrawal.getUser();

        if (user.getBalance().compareTo(withdrawal.getSum()) < 0) {
            throw new IllegalStateException("Insufficient balance!");
        }

        withdrawal.setEWithdrawalStatus(EWithdrawalStatus.APPROVED);

        user.setBalance(user.getBalance().subtract(withdrawal.getSum()));
        userRepository.save(user);

        return withdrawalRepository.save(withdrawal);
    }

}
