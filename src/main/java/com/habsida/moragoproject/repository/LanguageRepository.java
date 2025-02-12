package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.enums.ELanguage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language, Long> {
    Optional<Language> findByName(ELanguage name);

    Page<Language> findAll(Pageable pageable);
}
