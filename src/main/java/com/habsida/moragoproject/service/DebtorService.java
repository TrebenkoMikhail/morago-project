package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.dtos.PageDto;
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
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public Debtor createDebtor(DepositDto depositDto) {
        User user = userRepository.findById(depositDto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (user.getIsDebtor()) {
            throw new IllegalStateException("User is already a debtor.");
        }

        if (depositDto.getWon() == null || depositDto.getWon().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        Debtor debtor = new Debtor();
        debtor.setUser(user);
        debtor.setWon(depositDto.getWon());

        user.setIsDebtor(true);
        userRepository.save(user);

        return debtorRepository.save(debtor);
    }


    @Transactional(rollbackFor = Exception.class)
    public void deleteDebtor(Long id) {
        debtorRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public PageDto<Debtor> getAllDebtor(Pageable pageable) {
        Page<Debtor> debtors = debtorRepository.findAll(pageable);
        return new PageDto<>(debtors);
    }

    @Transactional(readOnly = true)
    public Debtor getById(Long id) {
        return debtorRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Debtor not found"));
    }
}
