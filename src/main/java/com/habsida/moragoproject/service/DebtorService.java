package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.DebtorRepository;
import com.habsida.moragoproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class DebtorService {
    private final DebtorRepository debtorRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    public Debtor getById(Long id) {
        return debtorRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Debtor not found"));
    }

    @Transactional
    public Debtor createDebtor(DepositDto depositDto) {
        User user = userService.getCurrentUser().orElseThrow(() -> new UserNotFoundException("You are not authorized"));
        if (user.getIsDebtor()) {
            throw new RuntimeException("User is already debtor");
        }
        Debtor debtor = new Debtor();
        debtor.setUser(user);
        debtor.setAccountHolder(depositDto.getAccountHolder());
        debtor.setNameOfBank(depositDto.getNameOfBank());
        debtor.setIsPaid(false);
        debtor.setWon(debtor.getWon());
        debtorRepository.save(debtor);
        user.setIsDebtor(true);
        user.setBalance(user.getBalance().add(depositDto.getWon()));
        userRepository.save(user);
        return debtor;
    }

    @Transactional
    public void deleteDebtor(Long id) {
        debtorRepository.deleteById(id);
    }

    public PageDto<Debtor> getAllDebtor(Pageable pageable) {
        Page<Debtor> debtors = debtorRepository.findAll(pageable);
        return new PageDto<>(debtors);
    }

}
