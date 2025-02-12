package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.PageDto;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public PageDto<TranslatorProfile> findAll(Pageable pageable) {
        Page<TranslatorProfile> translatorProfiles = translatorProfileRepository.findAll(pageable);
        return new PageDto<>(translatorProfiles);
    }

    @Transactional(rollbackFor = Exception.class)
    public TranslatorProfile save(TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile translatorProfile = new TranslatorProfile();
        translatorProfile.setIsAvailable(false);
        translatorProfile.setIsOnline(false);
        return saveOrUpdateProfile(translatorProfile, translatorProfileDto);
    }

    @Transactional(rollbackFor = Exception.class)
    public TranslatorProfile update(Long id, TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile existingTranslatorProfile = translatorProfileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Translator is not found"));
        return saveOrUpdateProfile(existingTranslatorProfile, translatorProfileDto);
    }

    private TranslatorProfile saveOrUpdateProfile(TranslatorProfile profile, TranslatorProfileDto dto) {
        setTranslatorProfileFields(profile, dto);
        profile.setLanguages(getLanguagesFromDto(dto.getLanguages()));
        profile.setThemes(getThemesFromDto(dto.getThemes()));
        return translatorProfileRepository.save(profile);
    }

    @Transactional(rollbackFor = Exception.class)
    public TranslatorProfile deleteById(Long id) {
        translatorProfileRepository.deleteById(id);
        return null;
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
                    .map(languageName -> {
                        ELanguage eLanguage = ELanguage.valueOf(languageName);
                        return languageRepository.findByName(eLanguage)
                                .orElseThrow(() -> new EntityNotFoundException("Language not found: " + eLanguage));
                    })
                    .collect(Collectors.toSet());
        }
        return new HashSet<>();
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

    public Optional<TranslatorProfile> getTranslatorById(Long id) {
        return translatorProfileRepository.findById(id);
    }
}
