package com.habsida.moragoproject.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class JwtRequest {
    private String phone;
    private String password;
    private String confirmPassword;
}
