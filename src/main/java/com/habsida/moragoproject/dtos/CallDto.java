package com.habsida.moragoproject.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CallDto {
    private Long translator_id;
    private Long theme_id;
    private Long call_id;
    private BigDecimal grade;
}
