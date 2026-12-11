package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.dtos.CallDto;
import com.habsida.moragoproject.models.dtos.FindTranslatorDto;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.service.CallService;
import com.habsida.moragoproject.service.UserProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/user")
public class UserProfileController {
    private final UserProfileService userProfileService;
    private final CallService callService;

    @PostMapping
    public Page<TranslatorProfile> getTranslators(@RequestBody @Valid FindTranslatorDto dto) {
        if (dto.isEmpty()) {
            return Page.empty();
        }
        return userProfileService.getTranslators(dto);
    }

    @PostMapping("/make-call")
    public ResponseEntity<?> makeCall(@RequestBody @Valid CallDto dto) {
        Long id = callService.createCall(dto.getTranslatorPhone(), dto.getThemeName());
        return ResponseEntity.ok(id);
    }

    @PostMapping("/end-call")
    public ResponseEntity<?> endCall(@RequestBody @Valid CallDto dto) {
        callService.endCall(dto.getCallId(), dto.getDurationMin());
        return ResponseEntity.ok("Call successfully ended");
    }
}
