package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.PageRequestDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.dtos.WithdrawalDto;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.models.entities.Withdrawal;
import com.habsida.moragoproject.service.WithdrawalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/updateWithdrawalById/{id}")
    public ResponseEntity<?> updateWithdrawalById(@PathVariable Long id, @RequestBody WithdrawalDto withdrawalDto) {
        Withdrawal updatedWithdrawal = withdrawalService.update(id, withdrawalDto);
        return ResponseEntity.ok(updatedWithdrawal);
    }

    @DeleteMapping("/deleteWithdrawalById/{id}")
    public ResponseEntity<?> deleteWithdrawalById(@PathVariable Long id) {
        Withdrawal withdrawal = withdrawalService.getById(id);
        withdrawalService.delete(withdrawal);
        return ResponseEntity.ok("Withdrawal deleted successfully");
    }

    @GetMapping("/getWithdrawalById/{id}")
    public ResponseEntity<Withdrawal> getWithdrawalById(@PathVariable Long id) {
        Withdrawal withdrawal = withdrawalService.getById(id);
        return ResponseEntity.ok(withdrawal);
    }

    @GetMapping("/getAllWithdrawals")
    public ResponseEntity<PageResponseDto<Withdrawal>> getAllWithdrawals() {
        PageResponseDto<Withdrawal> withdrawals = withdrawalService.getAllWithdrawals();
        return ResponseEntity.ok(withdrawals);
    }

    @GetMapping("/getWithdrawalByUser/{user}")
    public ResponseEntity<PageResponseDto<Withdrawal>> getWithdrawalByUser(@PathVariable User user, PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        PageResponseDto<Withdrawal> withdrawalByUser = withdrawalService.findByUser(user,pageable );
        return ResponseEntity.ok(withdrawalByUser);
    }
}
