package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.service.DebtorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/debtor")
public class DebtorController {
    private final DebtorService debtorService;

    @GetMapping("/getDebtorById/{id}")
    public ResponseEntity<Debtor> getDebtorVyId(@PathVariable Long id) {
        Debtor debtor = debtorService.getById(id);
        return ResponseEntity.ok(debtor);
    }
}
