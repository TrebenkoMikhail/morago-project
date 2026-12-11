package com.habsida.moragoproject.models.entities;

import com.habsida.moragoproject.models.enums.ECallStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;


@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "calls")
public class Call {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int duration;
    private BigDecimal sum;
    private BigDecimal commission;
    @Enumerated(EnumType.STRING)
    private ECallStatus status;
    @Column(name = "translator_has_rated")
    private boolean translatorHasRated;
    @Column(name = "user_has_rated")
    private boolean userHasRated;
    @Column(name = "updated_at")
    private Instant updatedAt;
    @Column(name = "created_at")
    private Instant createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caller_id")
    private User callerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id")
    private User recipientId;
    //private File file_id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "theme_id")
    private Theme themeId;

    @Column(name = "channel_name")
    private String channelName;
    @Column(name = "is_end_call")
    private boolean isEndCall;

    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
