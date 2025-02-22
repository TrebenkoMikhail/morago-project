package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.DepositDto;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.service.DepositService;
import com.habsida.moragoproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/balance")
public class DepositController {
    private final DepositService depositService;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> getUser() {
        User user = userService.getCurrentUser().orElseThrow(() -> new UsernameNotFoundException("Account not found"));
        return ResponseEntity.ok(user.getBalance());
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> createDeposit(@RequestBody DepositDto depositDto) {
        try {
            if (depositDto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            depositService.createDeposit(depositDto);
            return ResponseEntity.ok("Deposit successfully created.");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating deposit: " + e.getMessage());
        }
    }
}
