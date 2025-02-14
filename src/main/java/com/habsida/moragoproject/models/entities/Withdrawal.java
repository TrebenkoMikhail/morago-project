package com.habsida.moragoproject.models.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.habsida.moragoproject.models.enums.EDepositStatus;
import com.habsida.moragoproject.models.enums.EWithdrawalStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "withdrawals")
@Entity
public class Withdrawal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "account_number")
    private String accountNumber;
    @Column(name = "account_holder")
    private String accountHolder;
    @Column(name = "name_of_bank")
    private String nameOfBank;
    private BigDecimal sum;
    @Enumerated(EnumType.STRING)
    private EWithdrawalStatus eWithdrawalStatus;
    @Column(name = "created_at")
    private Instant createdAt;
    @Column(name = "updated_at")
    private Instant updatedAt;
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;
    @PrePersist
    public void prePersist() {
        this.createdAt = Instant.now();
    }
    @PreUpdate
    public void preUpdate () {
        this.updatedAt = Instant.now();
    }
}
