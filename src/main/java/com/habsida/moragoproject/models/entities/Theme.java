package com.habsida.moragoproject.models.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "themes")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Theme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "name")
    private String name;

    @Column(name = "korean_title")
    private String koreanTitle;

    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "night_price")
    private BigDecimal nightPrice;

    @Column(name = "description")
    private String description;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    public Theme(String name) {
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate () {

        this.updatedAt = LocalDateTime.now();
    }

    @ManyToMany(mappedBy = "themes")
    private Set<TranslatorProfile> translatorProfiles;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Categories category;

}
