package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Deposit;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.enums.EDepositStatus;
import com.habsida.moragoproject.repository.DepositRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositService {
    private final DepositRepository depositRepository;
    private final UserService userService;
    private final UserRepository userRepository;
    @Transactional(rollbackFor = RuntimeException.class)
    public void createDeposit(DepositDto depositDto) {
        User user = userService.getCurrentUser().orElseThrow(() -> new UserNotFoundException("Phone not found"));
        boolean hasPendingDeposit = !findByUser(user, EDepositStatus.WAITING).isEmpty();
        if (hasPendingDeposit) {
            throw new IllegalStateException("You have already waiting request");
        }
        if (user.getIsDebtor()) {
            if (depositDto.getWon().compareTo(BigDecimal.valueOf(10000)) > 0) {
                depositDto.setWon(depositDto.getWon().subtract(BigDecimal.valueOf(10000)));
                user.setIsDebtor(false);
                saveDeposit(depositDto, user);
                userRepository.save(user);
            } else if (depositDto.getWon().compareTo(BigDecimal.valueOf(10000)) < 0) {
                depositDto.setWon(depositDto.getWon().subtract(BigDecimal.valueOf(10000)));
                saveDeposit(depositDto, user);
            }
        } else {
            saveDeposit(depositDto, user);
        }
    }

    public PageDto<Deposit> findAll(Pageable pageable) {
        Page<Deposit> deposits = depositRepository.findAll(pageable);
        return new PageDto<>(deposits);
    }

    public void deleteById(Long id) {
        depositRepository.deleteById(id);
    }
    public Deposit getById(Long id) {
        return depositRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Deposit not found"));
    }
    @Transactional(readOnly = true)
    public List<Deposit> findByUser(User user, EDepositStatus status) {
        return depositRepository.findByUser(user, status);
    }
    public Deposit saveDeposit(DepositDto depositDto, User user) {
        Deposit deposit = new Deposit();
        deposit.setWon(depositDto.getWon());
        deposit.setCoin(depositDto.getWon());
        deposit.setAccountHolder(depositDto.getAccountHolder());
        deposit.setNameOfBank(depositDto.getNameOfBank());
        deposit.setEDepositStatus(EDepositStatus.WAITING);
        deposit.setUser(user);
        depositRepository.save(deposit);
        return deposit;
    }

}
