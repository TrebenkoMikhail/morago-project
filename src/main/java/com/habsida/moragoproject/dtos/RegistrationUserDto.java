package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.entities.Theme;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class RegistrationUserDto {
    private String phone;
    private String password;
    private String confirmPassword;
    private String firstname;
    private String lastname;
    private String dateOfBirth;
    private String email;
    private String levelOfKorean;
    private List<String> languages;
    private List<String> themes;
}
