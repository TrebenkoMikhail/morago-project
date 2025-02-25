package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.PageRequestDto;
import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.Rating;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/rating")
public class RatingController {
    private final RatingService ratingService;

    @GetMapping("/getRatingById/{id}")
    public ResponseEntity<Optional<Rating>> getRatingById(@PathVariable Long id) {
        Optional<Rating> rating = ratingService.getRatingById(id);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/getRatingByUser/{user}")
    public ResponseEntity<Optional<Rating>> getRatingByUser(@PathVariable User user) {
        Optional<Rating> rating = ratingService.getRatingByUser(user);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/getAllRating")
    public ResponseEntity<PageResponseDto<Rating>> getAllRating(@RequestBody PageRequestDto dto) {
        Pageable pageable = PageRequest.of(dto.getPage(), dto.getSize());
        return ResponseEntity.ok(ratingService.getAllRating(pageable));
    }
}
