package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.entities.Language;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class RegistrationUserDto {
    private String phone;
    private String password;
    private String confirmPassword;
    private String levelOfKorean;
    private Set<Language> languages;
}
