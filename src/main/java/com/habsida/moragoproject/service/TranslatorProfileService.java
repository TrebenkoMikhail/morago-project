package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.repository.LanguageRepository;
import com.habsida.moragoproject.repository.ThemeRepository;
import com.habsida.moragoproject.repository.TranslatorProfileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TranslatorProfileService {

    private final TranslatorProfileRepository translatorProfileRepository;
    private final LanguageRepository languageRepository;
    private final ThemeRepository themeRepository;


    @Transactional
    public TranslatorProfile save(TranslatorProfileDto translatorProfileDto) {

        TranslatorProfile translatorProfile = new TranslatorProfile();
        translatorProfile.setIsAvailable(false);
        translatorProfile.setIsOnline(false);

        setTranslatorProfileFields(translatorProfile, translatorProfileDto);

        Set<Language> languages = getLanguagesFromDto(translatorProfileDto.getLanguages());
        translatorProfile.setLanguages(languages);

        Set<Theme> themes = getThemesFromDto(translatorProfileDto.getThemes());
        translatorProfile.setThemes(themes);

        return translatorProfileRepository.save(translatorProfile);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public TranslatorProfile update(Long id, TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile existingTranslatorProfile = translatorProfileRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        setTranslatorProfileFields(existingTranslatorProfile, translatorProfileDto);

        Set<Language> languages = getLanguagesFromDto(translatorProfileDto.getLanguages());
        existingTranslatorProfile.setLanguages(languages);

        Set<Theme> themes = getThemesFromDto(translatorProfileDto.getThemes());
        existingTranslatorProfile.setThemes(themes);

        return translatorProfileRepository.save(existingTranslatorProfile);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void deleteById(Long id) {
        translatorProfileRepository.deleteById(id);
    }

    private void setTranslatorProfileFields(TranslatorProfile translatorProfile, TranslatorProfileDto translatorProfileDto) {
        if (translatorProfileDto.getDateOfBirth() != null && !translatorProfileDto.getDateOfBirth().isEmpty()) {
            translatorProfile.setDateOfBirth(translatorProfileDto.getDateOfBirth());
        }
        if (translatorProfileDto.getEmail() != null && !translatorProfileDto.getEmail().isEmpty()) {
            translatorProfile.setEmail(translatorProfileDto.getEmail());
        }
        if (translatorProfileDto.getLevelOfKorean() != null && !translatorProfileDto.getLevelOfKorean().isEmpty()) {
            translatorProfile.setLevelOfKorean(translatorProfileDto.getLevelOfKorean());
        }
    }

    private Set<Language> getLanguagesFromDto(List<String> languages) {
        if (languages != null && !languages.isEmpty()) {
            return languages.stream()
                    .map(languageName -> languageRepository.findByName(languageName)
                            .orElseThrow(() -> new EntityNotFoundException("Language not found: " + languageName)))
                    .collect(Collectors.toSet());
        }
        return new HashSet<>();
    }

    @Transactional(readOnly = true)
    public PageResponseDto<TranslatorProfile> findAll(Pageable pageable) {
        Page<TranslatorProfile> translatorProfiles = translatorProfileRepository.findAll(pageable);
        return new PageResponseDto<>(translatorProfiles);
    }

    private Set<Theme> getThemesFromDto(List<String> themes) {
        if (themes != null && !themes.isEmpty()) {
            Set<Theme> themeSet = themeRepository.findByNameIn(themes);
            if (themeSet.isEmpty()) {
                throw new EntityNotFoundException("Theme with " + themes + " was not found");
            }
            return themeSet;
        }
        return new HashSet<>();
    }

    @Transactional(readOnly = true)
    public Optional<TranslatorProfile> getTranslatorById(Long id) {
        return translatorProfileRepository.findById(id);
    }
}
