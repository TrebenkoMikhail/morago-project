package com.habsida.moragoproject.data;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.Theme;

import com.habsida.moragoproject.repository.LanguageRepository;
import com.habsida.moragoproject.repository.RoleRepository;
import com.habsida.moragoproject.repository.ThemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ThemeRepository themeRepository;
    private final RoleRepository roleRepository;
    private final LanguageRepository languageRepository;

    @Override
    public void run(String... args) {
        loadRoles();
        loadThemes();
        loadLanguages();
    }

    private void loadRoles() {
        if (roleRepository.count() == 0) {
            saveRole("ROLE_ADMIN");
            saveRole("ROLE_USER");
            saveRole("ROLE_TRANSLATOR");
            System.out.println("Roles loaded successfully.");
        }
    }

    private void saveRole(String roleName) {
        Role role = new Role();
        role.setName(roleName);
        role.setCreatedAt(LocalDateTime.now());
        roleRepository.save(role);
    }

    private void loadThemes() {
        if (themeRepository.count() == 0) {
            saveTheme("Пудонсан", "부동산", "부동신 내용");
            saveTheme("Маркет", "마켓", "마켓 내용");
            saveTheme("Банк", "은헹", "은행 내용");
            saveTheme("Больница", "병원", "병원 내용");
            saveTheme("Ресторан", "식당", "식당 내용");
            saveTheme("Такси", "택시", "택시 내용");
            System.out.println("Themes loaded successfully.");
        }
    }

    private void saveTheme(String name, String koreanTitle, String description) {
        Theme theme = Theme.builder()
                .createdAt(LocalDateTime.now())
                .name(name)
                .koreanTitle(koreanTitle)
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description(description)
                .updatedAt(LocalDateTime.now())
                .build();
        themeRepository.save(theme);
    }

    private void loadLanguages() {
        if (languageRepository.count() == 0) {
            saveLanguage("Русский");
            saveLanguage("Казахский");
            saveLanguage("Корейский");
            saveLanguage("Английский");
            System.out.println("Languages loaded successfully.");
        }
    }

    private void saveLanguage(String name) {
        Language language = new Language();
        language.setName(name);
        language.setCreatedAt(LocalDateTime.now());
        languageRepository.save(language);
    }

}
