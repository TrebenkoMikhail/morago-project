package com.habsida.moragoproject.dtos;

import lombok.Data;

@Data
public class JwtRequest {
    private String username;
    private String password;
}
