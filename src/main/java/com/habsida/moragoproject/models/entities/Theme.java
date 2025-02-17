package com.habsida.moragoproject.models.entities;

import com.habsida.moragoproject.models.enums.ECategory;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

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
    private Instant createdAt;
    private String name;
    private String koreanTitle;
    private BigDecimal price;
    private BigDecimal nightPrice;
    private String description;
    private Boolean isPopular;
    private Instant updatedAt;
    private Boolean isActive;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "icon_id")
    private File icon;
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private ECategory category;

    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate() {

        this.updatedAt = Instant.now();
    }


}
