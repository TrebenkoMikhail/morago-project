package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.TranslatorProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TranslatorProfileRepository extends JpaRepository<TranslatorProfile, Long> {
        Optional<TranslatorProfile> findById(Long id);
        Page<TranslatorProfile> findAll(Pageable pageable);
}
