package com.habsida.moragoproject.models.entities;

import com.habsida.moragoproject.models.enums.ENotificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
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
    private ENotificationStatus title;

    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private LocalDateTime time;

    @Column(nullable = false)
    private Long userId;

    public Notification() {
    }

    public Notification(ENotificationStatus title, String text, LocalDateTime date, Long userId) {
        this.title = title;
        this.text = text;
        this.date = date;
        this.userId = userId;
    }

    @PrePersist
    public void prePersist() {
        this.date = LocalDateTime.now();
        this.title = ENotificationStatus.PENDING;
    }
}
