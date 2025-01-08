package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.enums.ELanguage;
import com.habsida.moragoproject.repository.LanguageRepository;
import com.habsida.moragoproject.repository.ThemeRepository;
import com.habsida.moragoproject.repository.TranslatorProfileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TranslatorProfileService {

    private final TranslatorProfileRepository translatorProfileRepository;
    private final LanguageRepository languageRepository;
    private final ThemeRepository themeRepository;


    public List <TranslatorProfile> findAll () {
        return translatorProfileRepository.findAll();
    }
    @Transactional
    public TranslatorProfile save(TranslatorProfileDto translatorProfileDto) {

        TranslatorProfile translatorProfile = new TranslatorProfile();
        translatorProfile.setIsAvailable(false);
        translatorProfile.setIsOnline(false);

        if(translatorProfileDto.getDateOfBirth() != null && !translatorProfileDto.getDateOfBirth().isEmpty()) {
        translatorProfile.setDateOfBirth(translatorProfileDto.getDateOfBirth());
        }
        if(translatorProfileDto.getEmail() !=null && !translatorProfileDto.getEmail().isEmpty()) {
            translatorProfile.setEmail(translatorProfileDto.getEmail());
        }
        if (translatorProfileDto.getLevelOfKorean() !=null && !translatorProfileDto.getLevelOfKorean().isEmpty()) {
            translatorProfile.setLevelOfKorean(translatorProfileDto.getLevelOfKorean());
        }

        if (translatorProfileDto.getLanguages() != null && !translatorProfileDto.getLanguages().isEmpty()) {

            Set<Language> languages = translatorProfileDto.getLanguages()
                    .stream()
                    .map(languageName -> {
                        ELanguage eLanguage = ELanguage.valueOf(languageName);
                        return languageRepository.findByName(eLanguage)
                                .orElseThrow(() -> new EntityNotFoundException("Language not found: " + eLanguage));
                    })
                    .collect(Collectors.toSet());
            translatorProfile.setLanguages(languages);

        } else {
            translatorProfile.setLanguages(new HashSet<>());
        }

        if (translatorProfileDto.getThemes() != null) {
            List<String> themeNames = translatorProfileDto.getThemes();
            Set<Theme> themes = themeRepository.findByNameIn(themeNames);
            if (themes.isEmpty()) {
                throw new EntityNotFoundException("Theme with " + themeNames + " was not found");
            }
            translatorProfile.setThemes(themes);
        }
        return translatorProfileRepository.save(translatorProfile);
    }
    @Transactional
    public TranslatorProfile update(Long id, TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile existingTranslatorProfile = translatorProfileRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        existingTranslatorProfile.setDateOfBirth(translatorProfileDto.getDateOfBirth());
        existingTranslatorProfile.setEmail(translatorProfileDto.getEmail());
        existingTranslatorProfile.setLevelOfKorean(translatorProfileDto.getLevelOfKorean());

        Set<Language> languages = translatorProfileDto.getLanguages()
                .stream()
                .map(languageName -> {
                    ELanguage eLanguage = ELanguage.valueOf(languageName);
                    return languageRepository.findByName(eLanguage)
                            .orElseThrow(() -> new EntityNotFoundException("Language not found: " + eLanguage));
                })
                .collect(Collectors.toSet());
        existingTranslatorProfile.setLanguages(languages);

        List<String> themeNames = translatorProfileDto.getThemes();
        Set<Theme> themes = themeRepository.findByNameIn(themeNames);
        if (themes.isEmpty()) {
            throw new RuntimeException("Theme with " + translatorProfileDto.getThemes() + " was not found");
        }
        existingTranslatorProfile.setThemes(themes);

        return translatorProfileRepository.save(existingTranslatorProfile);
    }
    @Transactional
    public void deleteById(Long id) {
        translatorProfileRepository.deleteById(id);
    }
}
