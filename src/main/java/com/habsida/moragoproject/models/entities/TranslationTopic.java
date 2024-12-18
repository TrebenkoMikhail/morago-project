package com.habsida.moragoproject.models.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name = "translation_topics")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TranslationTopic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "topics")
    private Set<TranslatorProfile> translatorProfiles;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Categories category;
}
