package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.repository.TranslatorProfileRepository;
import com.habsida.moragoproject.service.TranslatorProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/translators")
public class TranslatorProfileController {

    private final TranslatorProfileRepository translatorProfileRepository;
    private final TranslatorProfileService translatorProfileService;

    @GetMapping
    public String translator() {
        return "Hello Translator!";
    }

    @PutMapping("/{id}")
    public ResponseEntity<TranslatorProfile> updateTranslatorProfile(@PathVariable Long id, @RequestBody TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile updatedTranslatorProfile = translatorProfileService.update(id, translatorProfileDto);
        return new ResponseEntity<>(updatedTranslatorProfile, HttpStatus.OK);
    }

}
