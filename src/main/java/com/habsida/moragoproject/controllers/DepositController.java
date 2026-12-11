package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.DepositDto;
import com.habsida.moragoproject.models.dtos.PageRequestDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.Deposit;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.service.DepositService;
import com.habsida.moragoproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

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

    @PostMapping("/createDeposit")
    public ResponseEntity<?> createDeposit(@RequestBody DepositDto depositDto, User user) {
        Deposit deposit = depositService.saveDeposit(depositDto, user);
        return ResponseEntity.ok(deposit);
    }

    @DeleteMapping("/deleteDeposit/{id}")
    public ResponseEntity<?> deleteDeposit(@PathVariable Long id) {
        depositService.deleteById(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Deposit deleted successfully"));
    }

    @GetMapping("/getDepositByUser/{user}")
    public ResponseEntity<PageResponseDto<Deposit>> getDepositByUser(@PathVariable User user, @RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        PageResponseDto<Deposit> deposit = depositService.findByUser(user, pageable);
        return ResponseEntity.ok(deposit);
    }

    @GetMapping("/getDepositById/{id}")
    public ResponseEntity<Deposit> getDepositById(@PathVariable Long id) {
        Deposit deposit = depositService.getById(id);
        return ResponseEntity.ok(deposit);
    }

    @GetMapping("/getAllDeposits")
    public ResponseEntity<PageResponseDto<Deposit>> getAllDeposits(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(depositService.findAll(pageable));
    }
}
