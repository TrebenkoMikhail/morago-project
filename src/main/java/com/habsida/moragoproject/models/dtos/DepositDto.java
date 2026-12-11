package com.habsida.moragoproject.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepositDto {
    private Long userId;
    private String accountHolder;
    private String nameOfBank;
    private BigDecimal won;

    public boolean isEmpty() {
        return (accountHolder == null || accountHolder.isBlank()) &&
                (nameOfBank == null || nameOfBank.isBlank());
    }
}
