package com.habsida.moragoproject.models.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
    private boolean status;
    private boolean translator_has_rated;
    private boolean user_has_rated;
    private LocalDateTime updated_at;
    private LocalDateTime created_at;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caller_id") // Изменено на уникальное имя столбца
    private User caller_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipient_id") // Изменено на уникальное имя столбца
    private User recipient_id;
    //private File file_id;
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "theme_id")
    private Theme theme_id;
    private int call_status;
    private String channel_name;
    private boolean is_end_call;
    @PrePersist
    public void prePersist() {
        this.created_at = LocalDateTime.now();
    }
    @PreUpdate
    public void preUpdate() {
        this.updated_at = LocalDateTime.now();
    }
}
