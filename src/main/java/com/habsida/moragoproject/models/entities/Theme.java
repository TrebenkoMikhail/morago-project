package com.habsida.moragoproject.models.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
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
    private Instant createdAt;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "icon_id")
    private File icon;

    @Column(name="updated_at")
    private Instant updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate () {

        this.updatedAt = Instant.now();
    }

    @ManyToMany(mappedBy = "themes")
    private Set<TranslatorProfile> translatorProfiles;
}
