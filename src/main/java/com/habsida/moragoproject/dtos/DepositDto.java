package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.enums.EDepositStatus;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@RequiredArgsConstructor
public class DepositDto {
    private Long userId;
    private String accountHolder;
    private String nameOfBank;
    private BigDecimal won;
    private EDepositStatus depositStatus;

    public boolean isEmpty() {
        return (accountHolder == null || accountHolder.isBlank()) &&
                (nameOfBank == null || nameOfBank.isBlank());
    }


}
