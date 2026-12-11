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
public class CoinDto {
    private BigDecimal coin;
    private BigDecimal won;

    public boolean isEmpty() {
        return (coin == null) &&
                (won == null);
    }
}
