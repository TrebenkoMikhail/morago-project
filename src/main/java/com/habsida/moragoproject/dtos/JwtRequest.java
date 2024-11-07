package com.habsida.moragoproject.dtos;

import lombok.Data;

@Data
public class JwtRequest {
    private String phone;
    private String password;
}
