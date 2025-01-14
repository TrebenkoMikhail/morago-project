package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.repository.ThemeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ThemeService {

    private final ThemeRepository themeRepository;

    public List<Theme> getAllThemes() {

        return themeRepository.findAll();
    }

    public Theme getThemeById(Long id) {

        return themeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Theme with" + id + " was not found"));
    }
    @Transactional
    public Theme createTheme(Theme theme) {

        return themeRepository.save(theme);
    }
    @Transactional
    public Theme updateTheme(Long id, Theme updateThemeDetails) {
        Theme theme = themeRepository.findById(id).orElseThrow(() -> new RuntimeException("Theme not found"));
        if (theme != null) {
            theme.setName(updateThemeDetails.getName());
            theme.setKoreanTitle(updateThemeDetails.getKoreanTitle());
            theme.setPrice(updateThemeDetails.getPrice());
            theme.setDescription(updateThemeDetails.getDescription());
            theme.setUpdatedAt(LocalDateTime.now());
            return themeRepository.save(theme);
        }
        return null;
    }
    @Transactional
    public void deleteTheme(Long id) {
        themeRepository.deleteById(id);
    }

    public Theme getThemeByName(String name) {
        return themeRepository.findByName(name);
    }

}
