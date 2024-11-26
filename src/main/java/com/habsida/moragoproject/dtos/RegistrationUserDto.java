package com.habsida.moragoproject.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class RegistrationUserDto {
    private String phone;
    private String password;
    private String confirmPassword;
}
