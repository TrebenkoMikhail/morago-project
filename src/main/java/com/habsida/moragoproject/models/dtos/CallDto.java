package com.habsida.moragoproject.models.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CallDto {
    private Long translatorId;
    private Long themeId;
    private Long callId;
    private BigDecimal grade;
    private int durationMin;
    private String themeName;
    private String translatorPhone;

}
