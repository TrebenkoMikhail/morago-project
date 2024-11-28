package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Theme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ThemeRepository extends JpaRepository<Theme, Long> {
    List <Theme> findByNameIn(List<String> themeNames);
}
