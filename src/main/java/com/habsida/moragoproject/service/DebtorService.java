package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.DebtorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DebtorService {
    private final DebtorRepository debtorRepository;
    private final UserService userService;
    @Transactional
    public void createDebtor(DepositDto depositDto){
        User user = userService.getCurrentUser().orElseThrow(()-> new UserNotFoundException("You are not authorized"));
        Debtor debtor = new Debtor();
        debtor.setUser(user);
        debtor.setAccountHolder(depositDto.getAccountHolder());
        debtor.setNameOfBank(depositDto.getNameOfBank());
        debtor.setIsPaid(false);
        debtorRepository.save(debtor);
    }
    @Transactional
    public void deleteDebtor(Long id){
        debtorRepository.deleteById(id);
    }
    public List<Debtor> getAllDebtor() {
        return debtorRepository.findAll();
    }
}
