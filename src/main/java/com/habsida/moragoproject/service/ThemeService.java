package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.Theme;
import com.habsida.moragoproject.repository.ThemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ThemeService {
    @Autowired
    private ThemeRepository themeRepository;

    public List<Theme> getAllThemes() {
        return themeRepository.findAll();
    }

    public Theme getThemeById(Long id) {
        return themeRepository.findById(id).orElse(null);
    }

    public Theme createTheme(Theme theme) {
        return themeRepository.save(theme);
    }
    public Theme updateTheme(Long id, Theme themeDetails) {
        Theme theme = themeRepository.findById(id).orElse(null);
        if (theme != null) {
            theme.setName(themeDetails.getName());
            theme.setKoreanTitle(themeDetails.getKoreanTitle());
            theme.setPrice(themeDetails.getPrice());
            theme.setDescription(themeDetails.getDescription());
            theme.setUpdatedAt(LocalDateTime.now());
            return themeRepository.save(theme);
        }
        return null;
    }

    public void deleteTheme(Long id) {
        themeRepository.deleteById(id);
    }

}
