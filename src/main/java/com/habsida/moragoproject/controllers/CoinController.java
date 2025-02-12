package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.CoinDto;
import com.habsida.moragoproject.service.CoinService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coins")
public class CoinController {
    private final CoinService coinService;

    @PostMapping
    public ResponseEntity<?> setCourse(@RequestBody CoinDto coinDto) {
        try {
            if (coinDto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            coinService.createCoin(coinDto);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok("Course set");
    }

    @PostMapping("/get")
    public ResponseEntity<?> getLastCourse() {
        return ResponseEntity.ok(coinService.getLastCourse());
    }
}
