package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface LanguageRepository extends JpaRepository<Language, Long> {
    Set<Language> findByNameIn(Set<Language> names);

}
