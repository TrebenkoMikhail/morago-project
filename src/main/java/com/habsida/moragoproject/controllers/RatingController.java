package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.RatingDto;
import com.habsida.moragoproject.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/rating")
public class RatingController {
    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<?> createRating(@RequestBody @Valid RatingDto dto) {
        try {
            if (dto.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("DTO is empty or information not full");
            }
            ratingService.createRating(dto.getGrade(), dto.getRecipientPhone());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.ok("Rating successfully created");
    }
}
