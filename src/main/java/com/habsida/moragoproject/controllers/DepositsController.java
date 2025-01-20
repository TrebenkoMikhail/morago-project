package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.DepositsDto;
import com.habsida.moragoproject.models.entities.Deposits;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.enums.NotificationStatus;
import com.habsida.moragoproject.service.NotificationService;
import com.habsida.moragoproject.service.DepositsService;
import com.habsida.moragoproject.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/balance")
public class DepositsController {
    private final DepositsService depositsService;
    private final UserService userService;
    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<?> getUser() {
        var user = userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("Account not found"));
        return ResponseEntity.ok(user.getBalance());
    }
    @PostMapping("/{userId/create}")
    public ResponseEntity<String> createDeposit(@PathVariable Long userId,
                                                @RequestParam BigDecimal amount,
                                                @RequestBody DepositsDto depositsDto) {
        try {
            depositsService.create(userId, amount, depositsDto);
            return ResponseEntity.ok("Deposit successfully created.");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating deposit: " + e.getMessage());
        }
    }
    @GetMapping("/depositTopUp")
    public ResponseEntity<String> topUpDeposit(
            @RequestParam Long userId,
            @RequestParam BigDecimal amount) {
        depositsService.topUpBalance(userId, amount);
        return ResponseEntity.ok("Your deposit has been topped up for " + amount);
    }

}
