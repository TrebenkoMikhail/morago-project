package com.habsida.moragoproject.data;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.enums.RoleTypes;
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
        adminRole.setName(RoleTypes.ADMIN);
        adminRole.setCreatedAt(LocalDateTime.now());
        roleRepository.save(adminRole);

        Role userRole = new Role();
        userRole.setName(RoleTypes.USER);
        userRole.setCreatedAt(LocalDateTime.now());
        roleRepository.save(userRole);

        Role translatorRole = new Role();
        translatorRole.setName(RoleTypes.TRANSLATOR);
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
            russian.setName("Русский");
            russian.setCreatedAt(LocalDateTime.now());
            languageRepository.save(russian);

            Language kazakh = new Language();
            kazakh.setName("Казахский");
            kazakh.setCreatedAt(LocalDateTime.now());
            languageRepository.save(kazakh);

            Language korean = new Language();
            korean.setName("Корейский");
            korean.setCreatedAt(LocalDateTime.now());
            languageRepository.save(korean);

            Language english = new Language();
            english.setName("Английский");
            english.setCreatedAt(LocalDateTime.now());
            languageRepository.save(english);

            Language uzbek = new Language();
            uzbek.setName("Узбекский");
            uzbek.setCreatedAt(LocalDateTime.now());
            languageRepository.save(uzbek);

            Language tajik = new Language();
            tajik.setName("Таджикский");
            tajik.setCreatedAt(LocalDateTime.now());
            languageRepository.save(tajik);
        }
        }
    }
