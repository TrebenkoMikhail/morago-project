package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.WithdrawalDto;
import com.habsida.moragoproject.service.WithdrawalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/withdrawal")
public class WithdrawalController {
    private final WithdrawalService withdrawalService;

    @PostMapping
    public ResponseEntity<?> createDeposit(@RequestBody WithdrawalDto dto) {
        try {
            if (dto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            withdrawalService.createWithdrawal(dto);
            return ResponseEntity.ok("Deposit successfully created.");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating deposit: " + e.getMessage());
        }
    }
}
