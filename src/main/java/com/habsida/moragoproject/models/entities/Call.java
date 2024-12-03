package com.habsida.moragoproject.models.entities;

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
    private Long caller_id;
    private Long recipient_id;
    private Long file_id;
    private Long theme_id;
    private int call_status;
    private String channel_name;
    private boolean is_end_call;
    @PrePersist
    public void prePersist() {
        this.created_at = LocalDateTime.now();
        this.updated_at = LocalDateTime.now();
    }
    @PreUpdate
    public void preUpdate() {
        this.updated_at = LocalDateTime.now();
    }
}
