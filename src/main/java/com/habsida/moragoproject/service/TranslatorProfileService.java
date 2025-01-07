package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.enums.NotificationType;
import com.habsida.moragoproject.repository.LanguageRepository;
import com.habsida.moragoproject.repository.ThemeRepository;
import com.habsida.moragoproject.repository.TranslatorProfileRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TranslatorProfileService {

    private final TranslatorProfileRepository translatorProfileRepository;
    private final LanguageRepository languageRepository;
    private final ThemeRepository themeRepository;
    private final ApprovalNotificationService notificationService;


    public List <TranslatorProfile> findAll () {
        return translatorProfileRepository.findAll();
    }

    public Optional<TranslatorProfile> getTranslatorById(Long id) {
        return translatorProfileRepository.findById(id);
    }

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

        if (translatorProfileDto.getLanguages() != null) {

            List<String> languagesNames = translatorProfileDto.getLanguages();

            List<Language> languages = languageRepository.findByNameIn(languagesNames);
            if (languages.isEmpty()) {
                throw new EntityNotFoundException("Language with " + languagesNames + " was not found");
            }
            translatorProfile.setLanguages(languages);
        } else {
            translatorProfile.setLanguages(new ArrayList<>());
        }

        if (translatorProfileDto.getThemes() != null) {
            List<String> themeNames = translatorProfileDto.getThemes();
            List<Theme> themes = themeRepository.findByNameIn(themeNames);
            if (themes.isEmpty()) {
                throw new EntityNotFoundException("Theme with " + themeNames + " was not found");
            }
            translatorProfile.setThemes(themes);
        }
        notificationService.createNotification(NotificationType.PENDING, "Translator ID: " + translatorProfile.getId());
        return translatorProfileRepository.save(translatorProfile);
    }
    public TranslatorProfile update(Long id, TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile existingTranslatorProfile = translatorProfileRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));
        existingTranslatorProfile.setDateOfBirth(translatorProfileDto.getDateOfBirth());
        existingTranslatorProfile.setEmail(translatorProfileDto.getEmail());
        existingTranslatorProfile.setLevelOfKorean(translatorProfileDto.getLevelOfKorean());

        List<Language> languages = languageRepository.findByNameIn(translatorProfileDto.getLanguages());

        if (languages.isEmpty()) {
            throw new RuntimeException("Language with " + translatorProfileDto.getLanguages() + " was not found");
        }
        existingTranslatorProfile.setLanguages(languages);

        List<String> themeNames = translatorProfileDto.getThemes();
        List<Theme> themes = themeRepository.findByNameIn(themeNames);
        if (themes.isEmpty()) {
            throw new RuntimeException("Theme with " + translatorProfileDto.getThemes() + " was not found");
        }
        existingTranslatorProfile.setThemes(themes);

        return translatorProfileRepository.save(existingTranslatorProfile);
    }
    public void deleteById(Long id) {
        translatorProfileRepository.deleteById(id);
    }
}
