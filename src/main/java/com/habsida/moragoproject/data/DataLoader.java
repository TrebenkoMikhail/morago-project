package com.habsida.moragoproject.data;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.enums.ELanguage;
import com.habsida.moragoproject.models.enums.ERole;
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
    public void run(String... args) throws Exception {

        if (roleRepository.count() == 0) {
        Role adminRole = new Role();
        adminRole.setName(ERole.ROLE_ADMIN);
        adminRole.setCreatedAt(LocalDateTime.now());
        roleRepository.save(adminRole);

        Role userRole = new Role();
        userRole.setName(ERole.ROLE_USER);
        userRole.setCreatedAt(LocalDateTime.now());
        roleRepository.save(userRole);

        Role translatorRole = new Role();
        translatorRole.setName(ERole.ROLE_TRANSLATOR);
        translatorRole.setCreatedAt(LocalDateTime.now());
        roleRepository.save(translatorRole);
    }

            if (themeRepository.count() == 0) {
                themeRepository.save(Theme.builder()
                        .createdAt(LocalDateTime.now())
                        .name("Пудонсан")
                        .koreanTitle("부동산")
                        .price(BigDecimal.ZERO)
                        .nightPrice(BigDecimal.ZERO)
                        .description("부동신 내용")
                        .updatedAt(LocalDateTime.now())
                        .build());
                themeRepository.save(Theme.builder()
                        .createdAt(LocalDateTime.now())
                        .name("Маркет")
                        .koreanTitle("마켓")
                        .price(BigDecimal.ZERO)
                        .nightPrice(BigDecimal.ZERO)
                        .description("마켓 내용")
                        .updatedAt(LocalDateTime.now())
                        .build());
                themeRepository.save(Theme.builder()
                        .createdAt(LocalDateTime.now())
                        .name("Банк")
                        .koreanTitle("은헹")
                        .price(BigDecimal.ZERO)
                        .nightPrice(BigDecimal.ZERO)
                        .description("은행 내용")
                        .updatedAt(LocalDateTime.now())
                        .build());

                themeRepository.save(Theme.builder()
                        .createdAt(LocalDateTime.now())
                        .name("Больница")
                        .koreanTitle("병원")
                        .price(BigDecimal.ZERO)
                        .nightPrice(BigDecimal.ZERO)
                        .description("병원 내용")
                        .updatedAt(LocalDateTime.now())
                        .build());
                themeRepository.save(Theme.builder()
                        .createdAt(LocalDateTime.now())
                        .name("Ресторан")
                        .koreanTitle("식당")
                        .price(BigDecimal.ZERO)
                        .nightPrice(BigDecimal.ZERO)
                        .description("식당 내용")
                        .updatedAt(LocalDateTime.now())
                        .build());
                themeRepository.save(Theme.builder()
                        .createdAt(LocalDateTime.now())
                        .name("Такси")
                        .koreanTitle("택시")
                        .price(BigDecimal.ZERO)
                        .nightPrice(BigDecimal.ZERO)
                        .description("택시 내용")
                        .updatedAt(LocalDateTime.now())
                        .build());

            }
        if (languageRepository.count() == 0) {
            Language russian = new Language();
            russian.setName(ELanguage.RUSSIAN);
            russian.setCreatedAt(LocalDateTime.now());
            languageRepository.save(russian);

            Language kazakh = new Language();
            kazakh.setName(ELanguage.KAZAKH);
            kazakh.setCreatedAt(LocalDateTime.now());
            languageRepository.save(kazakh);

            Language uzbek = new Language();
            uzbek.setName(ELanguage.UZBEK);
            uzbek.setCreatedAt(LocalDateTime.now());
            languageRepository.save(uzbek);

            Language english = new Language();
            english.setName(ELanguage.ENGLISH);
            english.setCreatedAt(LocalDateTime.now());
            languageRepository.save(english);

            Language tajik = new Language();
            tajik.setName(ELanguage.TAJIK);
            tajik.setCreatedAt(LocalDateTime.now());
            languageRepository.save(tajik);
        }
        }
    }
