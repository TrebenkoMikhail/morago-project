package com.habsida.moragoproject.models.entities;

import com.habsida.moragoproject.models.enums.NotificationType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private boolean approved;

    @Column(nullable = false)
    private boolean rejected = false;

    public Notification(NotificationType type, String description, LocalDateTime createdAt) {
        this.type = type;
        this.description = description;
        this.createdAt = createdAt;
    }

    public void approved() {
        this.approved = true;
        this.rejected = false;
    }

    public void reject() {
        this.rejected = true;
        this.approved = false;
    }
}
