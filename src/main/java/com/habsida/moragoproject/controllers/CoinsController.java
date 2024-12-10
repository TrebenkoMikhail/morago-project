package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.CoinsDto;
import com.habsida.moragoproject.service.CoinsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping ("/api/coins")
public class CoinsController {
    private final CoinsService coinsService;
    @PostMapping
    public ResponseEntity<?> setCourse(@RequestBody CoinsDto coinsDto) {
        try {
            coinsService.setCourse(coinsDto);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok("Course set");
    }
    @PostMapping("/get")
    public ResponseEntity<?> getLastCourse() {
        return ResponseEntity.ok(coinsService.getLastCourse());
    }
}
