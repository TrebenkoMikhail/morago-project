package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.DepositDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.DebtorRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class DebtorService {
    private final DebtorRepository debtorRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = RuntimeException.class)
    public Debtor createDebtor(DepositDto depositDto) {
        User user = userService.getCurrentUser().orElseThrow(() -> new UserNotFoundException("You are not authorized"));
        if (user.getIsDebtor()) {
            throw new RuntimeException("User is already debtor");
        }
        if (user.getBalance().compareTo(BigDecimal.valueOf(10000)) <= 0) {
            throw new RuntimeException("User already has enough balance");
        }
        Debtor debtor = new Debtor();
        debtor.setUser(user);
        debtor.setAccountHolder(depositDto.getAccountHolder());
        debtor.setNameOfBank(depositDto.getNameOfBank());
        debtor.setIsPaid(false);
        debtorRepository.save(debtor);
        user.setIsDebtor(true);
        user.setBalance(user.getBalance().add(BigDecimal.valueOf(10000)));
        userRepository.save(user);
        return debtor;
    }

    public void deleteDebtor(Long id) {
        debtorRepository.deleteById(id);
    }

    public PageResponseDto<Debtor> getAllDebtor(Pageable pageable) {
        Page<Debtor> debtors = debtorRepository.findAll(pageable);
        return new PageResponseDto<>(debtors);
    }

    public Debtor getById(Long id) {
        return debtorRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Debtor not found"));
    }
}
