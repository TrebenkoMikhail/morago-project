package com.habsida.moragoproject.data;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.enums.ECategory;
import com.habsida.moragoproject.models.enums.ELanguage;
import com.habsida.moragoproject.models.enums.ERole;
import com.habsida.moragoproject.repository.LanguageRepository;
import com.habsida.moragoproject.repository.RoleRepository;
import com.habsida.moragoproject.repository.ThemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ThemeRepository themeRepository;
    private final RoleRepository roleRepository;
    private final LanguageRepository languageRepository;

    @Override
    public void run(String... args) throws Exception {

        if (roleRepository.count() == 0) {
            createRoles();
        }

        if (themeRepository.count() == 0) {
            createThemes();
        }

        if (languageRepository.count() == 0) {
            createLanguages();
        }
    }

    private void createRoles() {
        Role adminRole = new Role();
        adminRole.setName(ERole.ROLE_ADMIN);
        adminRole.setCreatedAt(Instant.now());
        roleRepository.save(adminRole);

        Role userRole = new Role();
        userRole.setName(ERole.ROLE_USER);
        userRole.setCreatedAt(Instant.now());
        roleRepository.save(userRole);

        Role translatorRole = new Role();
        translatorRole.setName(ERole.ROLE_TRANSLATOR);
        translatorRole.setCreatedAt(Instant.now());
        roleRepository.save(translatorRole);
    }

    private void createThemes() {
        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Пудонсан")
                .category(ECategory.WORK)
                .koreanTitle("부동산")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("부동신 내용")
                .updatedAt(Instant.now())
                .build());

        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Маркет")
                .category(ECategory.BUSINESS)
                .koreanTitle("마켓")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("마켓 내용")
                .updatedAt(Instant.now())
                .build());

        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Банк")
                .category(ECategory.GOVERNMENT)
                .koreanTitle("은행")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("은행 내용")
                .updatedAt(Instant.now())
                .build());

        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Больница")
                .category(ECategory.MEDICINE)
                .koreanTitle("병원")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("병원 내용")
                .updatedAt(Instant.now())
                .build());

        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Ресторан")
                .category(ECategory.SERVICES)
                .koreanTitle("식당")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("식당 내용")
                .updatedAt(Instant.now())
                .build());

        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Такси")
                .category(ECategory.AUTO)
                .koreanTitle("택시")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("택시 내용")
                .updatedAt(Instant.now())
                .build());

        themeRepository.save(Theme.builder()
                .createdAt(Instant.now())
                .name("Экстренный вызов")
                .category(ECategory.EMERGENCY)
                .koreanTitle("응급 호출")
                .price(BigDecimal.ZERO)
                .nightPrice(BigDecimal.ZERO)
                .description("응급 호출 내용")
                .updatedAt(Instant.now())
                .build());
    }

    private void createLanguages() {
        Language russian = new Language();
        russian.setName(ELanguage.RUSSIAN);
        russian.setCreatedAt(Instant.now());
        languageRepository.save(russian);

        Language kazakh = new Language();
        kazakh.setName(ELanguage.KAZAKH);
        kazakh.setCreatedAt(Instant.now());
        languageRepository.save(kazakh);

        Language uzbek = new Language();
        uzbek.setName(ELanguage.UZBEK);
        uzbek.setCreatedAt(Instant.now());
        languageRepository.save(uzbek);

        Language english = new Language();
        english.setName(ELanguage.ENGLISH);
        english.setCreatedAt(Instant.now());
        languageRepository.save(english);

        Language tajik = new Language();
        tajik.setName(ELanguage.TAJIK);
        tajik.setCreatedAt(Instant.now());
        languageRepository.save(tajik);
    }
}
