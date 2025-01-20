package com.habsida.moragoproject.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepositsDto {
    private String account_holder;
    private String name_of_bank;
    private BigDecimal won;

}
