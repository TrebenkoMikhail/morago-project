package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.DepositDto;
import com.habsida.moragoproject.service.DebtorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/debtor")
public class DebtorController {
    private final DebtorService debtorService;

    @PostMapping()
    public ResponseEntity<?> createDebtor(@RequestBody DepositDto depositDto) {
        try {
            if (depositDto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            debtorService.createDebtor(depositDto);
            return ResponseEntity.ok("Debtor successfully created.");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating deposit: " + e.getMessage());
        }
    }
}
