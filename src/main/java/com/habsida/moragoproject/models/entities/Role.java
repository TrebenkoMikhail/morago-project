package com.habsida.moragoproject.models.entities;

import com.habsida.moragoproject.models.enums.ERole;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "roles")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ERole name;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate () {

        this.updatedAt = LocalDateTime.now();
    }

    public Role(ERole name) {
        this.name = name;
        this.createdAt = LocalDateTime.now(); // Устанавливаем время создания
    }
}
