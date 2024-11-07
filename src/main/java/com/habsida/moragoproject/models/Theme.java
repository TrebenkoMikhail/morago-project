package com.habsida.moragoproject.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "themes")
@Data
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
    private BigInteger nightPrice;

    @Column(name = "description")
    private String description;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    public Theme(LocalDateTime createdAt, String name, String koreanTitle, String description, LocalDateTime updatedAt) {
        this.createdAt = createdAt;
        this.name = name;
        this.koreanTitle = koreanTitle;
        this.description = description;
        this.updatedAt = updatedAt;
    }

    public void preUpdate () {
        this.updatedAt = LocalDateTime.now();
    }

    @ManyToMany(mappedBy = "themes")
    private Set<TranslatorProfile> translatorProfiles;
}
