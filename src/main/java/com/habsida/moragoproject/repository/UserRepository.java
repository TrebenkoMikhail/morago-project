package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByPhone(String phone);
    @Query("SELECT DISTINCT tp FROM TranslatorProfile tp " +
            "JOIN tp.languages l " +
            "JOIN tp.themes t " +
            "WHERE l.name IN :languages AND t.name IN :themes")
    List<TranslatorProfile> findTranslatorsByLanguagesAndThemes(@Param("languages") List<String> languages,
                                                                @Param("themes") List<String> themes);
}
