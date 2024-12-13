package com.habsida.moragoproject.models.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "translator_profiles")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TranslatorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "phone", nullable = false, unique = true)
    private String phone;

    @Column(name = "is_available")
    private Boolean isAvailable;

    @Column(name = "is_online")
    private Boolean isOnline;

    @Column(name = "level_of_korean")
    private String levelOfKorean;

    @ManyToMany
    @JoinTable(
            name = "translator_language",
            joinColumns = @JoinColumn(name = "translator_profile_id"),
            inverseJoinColumns = @JoinColumn(name = "language_id")
    )
    private Set<Language> languages;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
            name = "translator_profile_theme",
            joinColumns = @JoinColumn(name = "translator_profile_id"),
            inverseJoinColumns = @JoinColumn(name = "theme_id")
    )
    private Set<Theme> themes;

    @ManyToOne
    @JoinColumn(name = "topic_id")
    private TranslationTopic topics;

    public void setLanguages(Set<Language> languages) {
        if (this.languages != null) {
            this.languages.forEach(language -> language.getTranslatorProfiles().remove(this));
        }
        this.languages = languages != null ? languages : new HashSet<>();
        this.languages.forEach(language -> language.getTranslatorProfiles().add(this));
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void setUser(User user) {
        if (this.user != null) {
            this.user.getTranslatorProfiles();
        }
        this.user = user;
        if (user != null) {
            user.getTranslatorProfiles();
        }
    }
}
