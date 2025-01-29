package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByPhone(String phone);
    @Query("SELECT tp FROM TranslatorProfile tp " +
            "JOIN tp.user u " +
            "JOIN tp.languages l " +
            "JOIN tp.themes t " +
            "WHERE l.name = :language AND t.name = :theme ")
          /*  "ORDER BY u.rating DESC")*/
    Page<TranslatorProfile> findTranslatorsByLanguageAndTheme(String language,
                                                              String theme,
                                                              Pageable pageable);
    @Modifying
    @Query("UPDATE User u SET u.isActive = :isActive WHERE u.phone = :phone")
    void updateIsActiveByPhone(@Param("isActive") Boolean isActive, @Param("phone") String phone);
    Page<User> findAll(Pageable pageable);
}
