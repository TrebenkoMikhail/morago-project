package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.TranslatorProfileDto;
import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import com.habsida.moragoproject.repository.LanguageRepository;
import com.habsida.moragoproject.repository.TranslatorProfileRepository;
import com.habsida.moragoproject.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TranslatorProfileService {

    private final TranslatorProfileRepository translatorProfileRepository;
    private final LanguageRepository languageRepository;
    private final UserRepository userRepository;

    public List<TranslatorProfile> findAll() {
        return translatorProfileRepository.findAll();
    }

    public TranslatorProfile findByPhone(String phone) {
        return translatorProfileRepository.findByPhone(phone)
                .orElseThrow(() -> new EntityNotFoundException("TranslatorProfile with phone " + phone + " was not found"));
    }

    public TranslatorProfile save(TranslatorProfile translatorProfileDto) {
        TranslatorProfile translatorProfile = new TranslatorProfile();
        translatorProfile.setIsAvailable(false);
        translatorProfile.setIsOnline(false);

        translatorProfile.setLevelOfKorean(translatorProfileDto.getLevelOfKorean());
        translatorProfile.setLanguages(translatorProfileDto.getLanguages());

        if (translatorProfileDto.getPhone() != null) {
            User user = userRepository.findByPhone(translatorProfileDto.getPhone())
                    .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + translatorProfileDto.getPhone()));
            translatorProfile.setUser(user.getTranslatorProfiles().getUser());
        }

        TranslatorProfile savedProfile = translatorProfileRepository.save(translatorProfile);

        TranslatorProfile savedProfileDto = new TranslatorProfile();
        savedProfileDto.setPhone(savedProfile.getUser().toString());
        savedProfileDto.setLevelOfKorean(savedProfile.getLevelOfKorean());
        savedProfileDto.setLanguages(savedProfile.getLanguages());

        return savedProfileDto;
    }


    private TranslatorProfile getTranslatorProfile(TranslatorProfileDto translatorProfileDto, TranslatorProfile translatorProfile) {
        translatorProfile.setDateOfBirth(translatorProfileDto.getDateOfBirth());
        translatorProfile.setEmail(translatorProfileDto.getEmail());
        translatorProfile.setLevelOfKorean(translatorProfileDto.getLevelOfKorean());

        if (translatorProfileDto.getLanguages() != null && !translatorProfileDto.getLanguages().isEmpty()) {
            Set<Language> languageNames = translatorProfileDto.getLanguages();
            Set<Language> languages = languageRepository.findByNameIn(languageNames);
            if (languages.isEmpty()) {
                throw new EntityNotFoundException("No languages found for names: " + languageNames);
            }
            translatorProfile.setLanguages(languages);
        }

        return translatorProfileRepository.save(translatorProfile);
    }

    public TranslatorProfile update(Long id, TranslatorProfileDto translatorProfileDto) {
        TranslatorProfile existingTranslatorProfile = translatorProfileRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TranslatorProfile with id " + id + " was not found"));

        return getTranslatorProfile(translatorProfileDto, existingTranslatorProfile);
    }

    public void deleteById(Long id) {
        if (!translatorProfileRepository.existsById(id)) {
            throw new EntityNotFoundException("TranslatorProfile with id " + id + " was not found");
        }
        translatorProfileRepository.deleteById(id);
    }


}
