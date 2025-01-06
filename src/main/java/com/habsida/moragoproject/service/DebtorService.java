package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.models.entities.Deposits;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.DebtorRepository;
import com.habsida.moragoproject.repository.DepositsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DebtorService {
    private final DepositsRepository depositsRepository;
    private final DebtorRepository debtorRepository;
    private final UserService userService;
    public void createDebtor(Long userId){
        Deposits deposits = depositsRepository.findLastEntity(userId);
        User user = userService.getUserById(userId);
        Debtor debtor = new Debtor();
        debtor.setUser(user);
        debtor.setAccountHolder(debtor.getAccountHolder());
        debtor.setNameOfBank(deposits.getName_of_bank());
        debtor.setIsPaid(false);
        debtorRepository.save(debtor);
    }
}
