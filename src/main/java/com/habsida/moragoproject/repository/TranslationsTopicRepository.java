package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.TranslationTopic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TranslationsTopicRepository extends JpaRepository<TranslationTopic, Long> {

}
