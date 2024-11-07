package com.habsida.moragoproject.data;

import com.habsida.moragoproject.models.Theme;
import com.habsida.moragoproject.repository.ThemeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ThemeRepository themeRepository;

    public DataLoader(ThemeRepository themeRepository) {
        this.themeRepository = themeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (themeRepository.count() == 0) {
            themeRepository.save(new Theme(LocalDateTime.now(), "Пудонсан", "Пудонсан", "Описание темы", LocalDateTime.now()));
            themeRepository.save(new Theme(LocalDateTime.now(), "Маркет", "Маркет", "Описание темы", LocalDateTime.now()));
            themeRepository.save(new Theme(LocalDateTime.now(), "Банк", "Банк", "Описание темы", LocalDateTime.now()));
            themeRepository.save(new Theme(LocalDateTime.now(), "Больница", "Больница", "Описание темы", LocalDateTime.now()));
            themeRepository.save(new Theme(LocalDateTime.now(), "Ресторан", "Ресторан", "Описание темы", LocalDateTime.now()));
            themeRepository.save(new Theme(LocalDateTime.now(), "Такси", "Такси", "Описание темы", LocalDateTime.now()));
        }
    }
}
