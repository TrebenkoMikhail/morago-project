package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.models.entities.Deposit;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.enums.EDepositStatus;
import com.habsida.moragoproject.repository.DebtorRepository;
import com.habsida.moragoproject.repository.DepositRepository;
import com.habsida.moragoproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositService {
    private final DepositRepository depositRepository;
    private final UserService userService;
    private final DebtorRepository debtorRepository;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public Deposit createDeposit(DepositDto depositDto) {
        User user = userService.getCurrentUser()
                .orElseThrow(() -> new UserNotFoundException("Phone not found"));

        boolean hasPendingDeposit = depositRepository.findByUser(user).stream()
                .anyMatch(deposit -> EDepositStatus.WAITING.equals(deposit.getEDepositStatus()));

        if (hasPendingDeposit) {
            throw new IllegalStateException("You have already a pending deposit request.");
        }

        if (user.getIsDebtor()) {
            Debtor debtor = debtorRepository.findLastEntity(user.getId());
            if (debtor == null) {
                throw new IllegalStateException("No debtor record found for this user.");
            }

            int compareResult = depositDto.getWon().compareTo(debtor.getWon());

            if (compareResult > 0) {
                depositDto.setWon(depositDto.getWon().subtract(debtor.getWon()));
                user.setIsDebtor(false);
                saveDeposit(depositDto, user);
                userRepository.save(user);
                debtorRepository.delete(debtor);
            } else if (compareResult == 0) {
                user.setIsDebtor(false);
                userRepository.save(user);
                debtorRepository.delete(debtor);
            } else {
                debtor.setWon(debtor.getWon().subtract(depositDto.getWon()));
                debtorRepository.save(debtor);
            }
        } else {
            saveDeposit(depositDto, user);
        }
        return null;
    }


    public PageDto<Deposit> findAll(Pageable pageable) {
        Page<Deposit> deposits = depositRepository.findAll(pageable);
        return new PageDto<>(deposits);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        depositRepository.deleteById(id);
    }

    public Deposit getById(Long id) {
        return depositRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Deposit not found"));
    }

    public List<Deposit> findByUser(User user) {
        return depositRepository.findByUser(user);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveDeposit(DepositDto depositDto, User user) {
        Deposit deposit = new Deposit();
        deposit.setWon(depositDto.getWon());
        deposit.setCoin(depositDto.getWon());
        deposit.setAccountHolder(depositDto.getAccountHolder());
        deposit.setNameOfBank(depositDto.getNameOfBank());
        deposit.setEDepositStatus(EDepositStatus.WAITING);
        deposit.setUser(user);
        depositRepository.save(deposit);
    }

}
