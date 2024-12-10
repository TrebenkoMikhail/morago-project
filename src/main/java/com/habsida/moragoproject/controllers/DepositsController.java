package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.DepositsDto;
import com.habsida.moragoproject.service.DepositsService;
import com.habsida.moragoproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/balance")
public class DepositsController {
    private final DepositsService depositsService;
    private final UserService userService;
    @PostMapping
    public ResponseEntity<?> getUser() {
        var user = userService.getCurrentUser().orElseThrow(()->new UsernameNotFoundException("Account not found"));
        return ResponseEntity.ok(user.getBalance());
    }
    @PostMapping("/deposit")
    public ResponseEntity<?> createDeposit(@RequestBody DepositsDto depositsDto) {
        try {
            depositsService.create(depositsDto);
            return ResponseEntity.ok("Deposit successfully created.");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating deposit: " + e.getMessage());
        }
    }


}
