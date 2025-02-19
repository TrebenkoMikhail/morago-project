package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.dtos.WithdrawalDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.Withdrawal;
import com.habsida.moragoproject.models.enums.EWithdrawalStatus;
import com.habsida.moragoproject.repository.WithdrawalRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WithdrawalService {
    private final WithdrawalRepository withdrawalRepository;
    private final UserService userService;

    public Withdrawal getById(Long id) {
        return withdrawalRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Withdrawal not found"));
    }

    public PageDto<Withdrawal> getAllWithdrawals() {
        return (PageDto<Withdrawal>) withdrawalRepository.findAll();
    }

    @Transactional(readOnly = true)
    public PageDto<Withdrawal> findByUser(User user) {
        return withdrawalRepository.findByUser(user);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public Withdrawal createWithdrawal(WithdrawalDto withdrawalDto) {
        User user = userService.getCurrentUser().orElseThrow(() -> new UserNotFoundException("User not found"));
        boolean hasPendingWithdrawal = findByUser(user).getContent().stream()
                .anyMatch(withdrawal -> withdrawal.getEWithdrawalStatus() == EWithdrawalStatus.WAITING);

        if (hasPendingWithdrawal) {
            throw new IllegalStateException("You have already waiting request");
        }
        if (withdrawalDto.getSum().compareTo(user.getBalance()) >= 0) {
            Withdrawal withdrawal = new Withdrawal();
            withdrawal.setUser(user);
            withdrawal.setSum(withdrawalDto.getSum());
            withdrawal.setEWithdrawalStatus(EWithdrawalStatus.WAITING);
            withdrawal.setNameOfBank(withdrawalDto.getNameOfBank());
            withdrawal.setAccountNumber(withdrawalDto.getAccountNumber());
            withdrawal.setAccountHolder(withdrawalDto.getAccountHolder());
            withdrawalRepository.save(withdrawal);
        }
        return null;
    }

    public Withdrawal update(Long id, WithdrawalDto withdrawalDto) {
        Withdrawal withdrawal = getById(id);
        withdrawal.setSum(withdrawal.getSum());
        withdrawal.setAccountHolder(withdrawalDto.getAccountHolder());
        withdrawal.setAccountNumber(withdrawalDto.getAccountNumber());
        withdrawal.setNameOfBank(withdrawalDto.getNameOfBank());
        return withdrawalRepository.save(withdrawal);
    }

    public void delete(Withdrawal withdrawal) {
        withdrawalRepository.delete(withdrawal);
    }

}
