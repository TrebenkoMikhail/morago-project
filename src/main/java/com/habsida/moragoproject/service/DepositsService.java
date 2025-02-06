package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.DepositsDto;
import com.habsida.moragoproject.models.entities.Deposits;
import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.enums.NotificationStatus;
import com.habsida.moragoproject.repository.DepositsRepository;
import com.habsida.moragoproject.repository.NotificationRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositsService {
    private final DepositsRepository depositsRepository;
    private final CoinsService coinsService;
    private final UserService userService;
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public void create(Long userId, BigDecimal amount, DepositsDto depositsDto) {
        Deposits deposits = new Deposits();
        deposits.setWon(depositsDto.getWon());
        deposits.setCoin(coinsService.getCourse(depositsDto.getWon()));
        deposits.setAccount_holder(depositsDto.getAccount_holder());
        deposits.setName_of_bank(depositsDto.getName_of_bank());

        Notification notification = new Notification();
        deposits.setStatus(NotificationStatus.PENDING);
        notification.setText(String.format("User %s requested a top-up of %s coins", depositsDto.getAccount_holder(), amount));
        notification.setDate(LocalDateTime.now());
        notification.setUserId(userId);
        notificationRepository.save(notification);
        deposits.setUser(userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("Phone not found")));
        depositsRepository.save(deposits);
    }

    public List<Deposits> getDepositsByUserId(Long userId) {
        return depositsRepository.findByUserId(userId);
    }
    public void approveDeposit(Long depositId) {
        Deposits deposit = depositsRepository.findById(depositId).orElseThrow(() -> new IllegalArgumentException("Deposit not found"));
        if (deposit.getStatus() != NotificationStatus.PENDING) {
            throw new IllegalStateException("Deposit is not PENDING status");
        }
        deposit.setStatus(NotificationStatus.APPROVED);
        depositsRepository.save(deposit);
        User user = deposit.getUser();
        user.setBalance(user.getBalance().add(deposit.getCoin()));
        userRepository.save(user);

        Notification notification = (Notification) notificationRepository.findByTitleAndUserId(NotificationStatus.APPROVED, user.getId());
        notification.setTitle(NotificationStatus.APPROVED);
        notificationRepository.save(notification);
    }

    @Transactional
    public void rejectDeposit(Long depositId, String reason) {
        Deposits deposit = depositsRepository.findById(depositId)
                .orElseThrow(() -> new IllegalArgumentException("Deposit not found"));

        if (deposit.getStatus() != NotificationStatus.PENDING) {
            throw new IllegalStateException("Deposit is not in PENDING status");
        }

        deposit.setStatus(NotificationStatus.REJECTED);
        depositsRepository.save(deposit);

        Notification notification = (Notification) notificationRepository.findByTitleAndUserId(NotificationStatus.REJECTED, deposit.getUser().getId());
        notification.setTitle(NotificationStatus.REJECTED);
        notification.setText(notification.getText() + "\nReason: " + reason);
        notificationRepository.save(notification);
    }
    public  void save(Deposits deposits) {
        depositsRepository.save(deposits);
    }
    @Transactional
    public void topUpBalance(Long userId, BigDecimal amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Deposits deposit = new Deposits();
        deposit.setAccount_holder(String.valueOf(user));
        deposit.setName_of_bank("Default Bank"); // Если банк не передается
        deposit.setCoin(amount);
        deposit.setStatus(NotificationStatus.PENDING);
        deposit.setUser(user);

        depositsRepository.save(deposit);
    }
}
