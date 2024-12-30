package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositsDto;
import com.habsida.moragoproject.models.ApprovalNotification;
import com.habsida.moragoproject.models.entities.Deposits;
import com.habsida.moragoproject.models.enums.Notification;
import com.habsida.moragoproject.models.enums.Status;
import com.habsida.moragoproject.repository.DepositsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class DepositsService {
    private final DepositsRepository depositsRepository;
    private final CoinsService coinsService;
    private final UserService userService;
    private final ApprovalNotificationService approvalService;

    public Deposits create(DepositsDto depositsDto) {
        Deposits deposits = new Deposits();
        deposits.setWon(depositsDto.getWon());
        deposits.setCoin(coinsService.getCourse(depositsDto.getWon()));
        deposits.setAccount_holder(depositsDto.getAccount_holder());
        deposits.setName_of_bank(depositsDto.getName_of_bank());
        deposits.setStatus(Status.NOT_PAID);
        deposits.setUser(userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("Phone not found")));
        depositsRepository.save(deposits);
        return deposits;
    }

    public void topUpBalance(Long userId, BigDecimal amount) {
        approvalService.addTask(new ApprovalNotification(
                Notification.PENDING,
                "Пополнение баланса пользователя: " + userId,
                " на сумму " + amount
        ));
    }

}
