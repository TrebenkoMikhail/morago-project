package com.habsida.moragoproject.models.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RatingDto {
    private BigDecimal grade;
    private String recipientPhone;

    public boolean isEmpty() {
        return (grade == null) &&
                (recipientPhone == null || recipientPhone.isBlank());
    }
}
