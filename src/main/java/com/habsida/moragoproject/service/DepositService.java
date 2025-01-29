package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.exceptions.UserNotFoundException;
import com.habsida.moragoproject.models.entities.Deposit;
import com.habsida.moragoproject.models.enums.EDepositStatus;
import com.habsida.moragoproject.repository.DepositRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DepositService {
    private final DepositRepository depositRepository;
    private final UserService userService;
    @Transactional
    public void create(DepositDto depositDto) {
        Deposit deposit = new Deposit();
        deposit.setWon(depositDto.getWon());
        deposit.setCoin(depositDto.getWon());
        deposit.setAccountHolder(depositDto.getAccountHolder());
        deposit.setNameOfBank(depositDto.getNameOfBank());
        deposit.setEDepositStatus(EDepositStatus.NOT_PAID);
        deposit.setUser(userService.getCurrentUser().orElseThrow(()->new UserNotFoundException("Phone not found")));
        depositRepository.save(deposit);
    }
    public PageDto<Deposit> findAll(Pageable pageable) {
        Page<Deposit> deposits = depositRepository.findAll(pageable);
        return new PageDto<>(deposits);
    }

}
