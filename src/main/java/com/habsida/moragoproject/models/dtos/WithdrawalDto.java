package com.habsida.moragoproject.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WithdrawalDto {
    private String accountNumber;
    private String accountHolder;
    private String nameOfBank;
    private BigDecimal sum;
    public boolean isEmpty() {
        return (accountHolder == null || accountHolder.isBlank()) &&
                (nameOfBank == null || nameOfBank.isBlank());
    }
}
