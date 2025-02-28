package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.dtos.PageResponseDto;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.repository.ThemeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ThemeService {

    private final ThemeRepository themeRepository;

    @Transactional
    public Theme createTheme(Theme theme) {
        return themeRepository.save(theme);
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public Theme updateTheme(Long id, Theme updateThemeDetails) {
        Theme theme = themeRepository.findById(id).orElseThrow(() -> new RuntimeException("Theme not found"));
        if (theme != null) {
            theme.setName(updateThemeDetails.getName());
            theme.setKoreanTitle(updateThemeDetails.getKoreanTitle());
            theme.setPrice(updateThemeDetails.getPrice());
            theme.setDescription(updateThemeDetails.getDescription());
            theme.setUpdatedAt(Instant.now());
            return themeRepository.save(theme);
        }
        return null;
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public void deleteTheme(Long id) {
        themeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Theme getThemeByName(String name) {
        return themeRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    public PageResponseDto<Theme> getAllThemes(Pageable pageable) {
        Page<Theme> themes = themeRepository.findAll(pageable);
        return new PageResponseDto<>(themes);
    }

    @Transactional(readOnly = true)
    public Theme getThemeById(Long id) {

        return themeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Theme with" + id + " was not found"));
    }
}
