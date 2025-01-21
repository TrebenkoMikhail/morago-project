package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.dtos.UserProfileGetTranslator;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.UserProfile;
import com.habsida.moragoproject.repository.UserRepository;
import com.habsida.moragoproject.service.TranslatorProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/user")
public class UserProfileController {
    private final UserRepository userRepository;

    @PostMapping("/translators")
    public ResponseEntity<?> getTranslator(@RequestBody UserProfileGetTranslator userProfileGetTranslator){
        List<TranslatorProfile> translatorProfiles = userRepository.findTranslatorsByLanguagesAndThemes(userProfileGetTranslator.getLanguages(),userProfileGetTranslator.getThemes());
        return ResponseEntity.ok(translatorProfiles);
    }
}
