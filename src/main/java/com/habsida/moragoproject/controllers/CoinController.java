package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.CoinDto;
import com.habsida.moragoproject.models.entities.Coin;
import com.habsida.moragoproject.service.CoinService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coins")
public class CoinController {
    private final CoinService coinService;

    @GetMapping("/getCoinLastCourse")
    public ResponseEntity<?> getLastCourse() {
        return ResponseEntity.ok(coinService.getLastCourse());
    }

    @GetMapping("/getAllCoins")
    public ResponseEntity<List<Coin>> getAllCoins() {
        List<Coin> allCoins = coinService.getAllCoin();
        return ResponseEntity.ok(allCoins);
    }

    @GetMapping("/getCoinById/{id}")
    public ResponseEntity<Optional<Coin>> getCoinById(@PathVariable Long id) {
        Optional<Coin> coin = coinService.getCoinById(id);
        return ResponseEntity.ok(coin);
    }

}
