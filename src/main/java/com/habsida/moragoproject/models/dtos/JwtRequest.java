package com.habsida.moragoproject.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class JwtRequest {
    private String phone;
    private String password;

    public boolean isEmpty() {
        return (phone == null || phone.isBlank()) &&
                (password == null || password.isBlank());
    }
}
