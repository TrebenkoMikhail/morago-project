package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.repository.LanguageRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LanguageService {
    private final LanguageRepository languageRepository;

    public List<Language> getAllLanguages() {
        return languageRepository.findAll();
    }

    public Language getLanguageById(Long id) {
        return languageRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("language with" + id + " was not found"));
    }

    public Language createLanguage(Language language) {
        return languageRepository.save(language);
    }

    public Language updateLanguage(Long id, Language language) {
        Language languageToUpdate = languageRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Language with" + id + " was not found"));
        languageToUpdate.setName(language.getName());
        languageRepository.save(languageToUpdate);
        return languageToUpdate;
    }

    public void deleteLanguage(Long id) {
        languageRepository.deleteById(id);
    }
}
