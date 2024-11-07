package com.habsida.moragoproject.dtos;

import lombok.Data;

@Data
public class RegistrationUserDto {
    private String phone;
    private String password;
    private String confirmPassword;
}
