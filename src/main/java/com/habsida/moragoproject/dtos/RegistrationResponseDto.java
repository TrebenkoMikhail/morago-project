package com.habsida.moragoproject.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegistrationResponseDto {

    private Long userId;
    private String phone;
    private String message;

}
