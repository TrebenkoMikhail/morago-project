package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.DepositDto;
import com.habsida.moragoproject.models.dtos.PageRequestDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.Debtor;
import com.habsida.moragoproject.service.DebtorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/debtor")
public class DebtorController {
    private final DebtorService debtorService;

    @PostMapping("/createDebtor")
    public ResponseEntity<?> createDebtor(@RequestBody DepositDto depositDto) {
        try {
            Debtor newDebtor = debtorService.createDebtor(depositDto);
            return ResponseEntity.ok(newDebtor);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating debtor.");
        }
    }

    @GetMapping("/getAllDebtors")
    public ResponseEntity<PageResponseDto<Debtor>> getAllDebtors(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(debtorService.getAllDebtor(pageable));
    }

    @GetMapping("/getDebtorById/{id}")
    public ResponseEntity<Debtor> getDebtorById(@PathVariable Long id) {
        Debtor debtor = debtorService.getById(id);
        return ResponseEntity.ok(debtor);
    }

}
