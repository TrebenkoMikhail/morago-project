package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.dtos.WithdrawalDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.Withdrawal;
import com.habsida.moragoproject.models.enums.EWithdrawalStatus;
import com.habsida.moragoproject.repository.WithdrawalRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WithdrawalService {
    private final WithdrawalRepository withdrawalRepository;
    private final UserService userService;

    @Transactional(rollbackFor = RuntimeException.class)
    public Withdrawal createWithdrawal(WithdrawalDto withdrawalDto) {
        User user = userService.getCurrentUser()
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "createdAt"));
        if (!withdrawalRepository.findByUser(user, pageable).stream()
                .anyMatch(w -> w.getEWithdrawalStatus() == EWithdrawalStatus.WAITING)) {
            throw new IllegalStateException("You have already waiting request");
        }

        if (withdrawalDto.getSum().compareTo(user.getBalance()) > 0) {
            throw new IllegalStateException("Insufficient balance for withdrawal.");
        }

        Withdrawal withdrawal = new Withdrawal();
        withdrawal.setUser(user);
        withdrawal.setSum(withdrawalDto.getSum());
        withdrawal.setEWithdrawalStatus(EWithdrawalStatus.WAITING);
        withdrawal.setNameOfBank(withdrawalDto.getNameOfBank());
        withdrawal.setAccountNumber(withdrawalDto.getAccountNumber());
        withdrawal.setAccountHolder(withdrawalDto.getAccountHolder());

        return withdrawalRepository.save(withdrawal);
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

    public Withdrawal getById(Long id) {
        return withdrawalRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Withdrawal not found"));
    }

    @Transactional(readOnly = true)
    public PageResponseDto<Withdrawal> findByUser(User user, Pageable pageable) {
        return (PageResponseDto<Withdrawal>) withdrawalRepository.findByUser(user, pageable);
    }

    public PageResponseDto<Withdrawal> getAllWithdrawals() {
        return (PageResponseDto<Withdrawal>) withdrawalRepository.findAll();
    }
}
