package com.habsida.moragoproject.service;

import com.habsida.moragoproject.dtos.LanguageDto;
import com.habsida.moragoproject.dtos.PageDto;
import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.repository.LanguageRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LanguageService {
    private final LanguageRepository languageRepository;

    @Transactional(readOnly = true)
    public PageDto<Language> getAllLanguages(Pageable pageable) {
        Page<Language> languages = languageRepository.findAll(pageable);
        return new PageDto<>(languages);
    }

    @Transactional(readOnly = true)
    public Language getLanguageById(Long id) {
        return languageRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("language with ID " + id + " not found"));
    }

    @Transactional(rollbackFor = Exception.class)
    public Language createLanguage(Language language) {
        if (language.getName() != null) {
            Optional<Language> existingLanguage = languageRepository.findByName(language.getName());
            return existingLanguage.orElseThrow(() -> new RuntimeException("Language not found"));
        }

        return language;
    }

    @Transactional(rollbackFor = Exception.class)
    public Language updateLanguage(Long id, LanguageDto languageDto) {
        Language languageToUpdate = getLanguageById(id);
        if (languageDto.getName() != null) {
            languageToUpdate.setName(languageDto.getName());
        }
        return languageRepository.save(languageToUpdate);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteLanguage(Long id) {
        languageRepository.deleteById(id);
    }
}
