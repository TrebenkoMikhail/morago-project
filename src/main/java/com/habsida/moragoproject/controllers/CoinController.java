package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.CoinDto;
import com.habsida.moragoproject.models.dtos.PageRequestDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.Coin;
import com.habsida.moragoproject.service.CoinService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coins")
public class CoinController {
    private final CoinService coinService;

    @PostMapping("/setCoinCourse")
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

    @PostMapping("/updateCoinById/{id}")
    public ResponseEntity<Coin> updateCoinById(@PathVariable Long id, @RequestBody CoinDto coinDto) {
        Coin coin = coinService.updateCoinById(id, coinDto);
        return ResponseEntity.ok(coin);
    }

    @DeleteMapping("/deleteCoinById/{id}")
    public ResponseEntity<?> deleteCoinById(@PathVariable Long id) {
        coinService.deleteCoin(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Coin deleted successfully"));
    }


    @GetMapping("/getCoinLastCourse")
    public ResponseEntity<?> getLastCourse() {
        return ResponseEntity.ok(coinService.getLastCourse());
    }

    @GetMapping("/getAllCoins")
    public ResponseEntity<PageResponseDto<Coin>> getAllCoins(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(coinService.getAllCoins(pageable));
    }

    @GetMapping("/getCoinById/{id}")
    public ResponseEntity<Optional<Coin>> getCoinById(@PathVariable Long id) {
        Optional<Coin> coin = coinService.getCoinById(id);
        return ResponseEntity.ok(coin);
    }

}
