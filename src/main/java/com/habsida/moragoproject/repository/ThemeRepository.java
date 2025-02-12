package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Theme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface ThemeRepository extends JpaRepository<Theme, Long> {
    Set<Theme> findByNameIn(List<String> themeNames);

    Theme findByName(String name);

    Page<Theme> findAll(Pageable pageable);
}
