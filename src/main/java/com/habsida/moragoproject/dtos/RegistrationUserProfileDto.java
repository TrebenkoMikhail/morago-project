package com.habsida.moragoproject.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class RegistrationUserProfileDto {


    @NotBlank(message = "Телефон не может быть пустым")
    @Size(max = 100, message = "Телефон слишком длинный")
    private String phone;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(max = 255, message = "Пароль слишком длинный")
    private String password;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(max = 255, message = "Пароль слишком длинный")
    private String confirmPassword;

    @NotBlank(message = "Имя не может быть пустым")
    @Size(max = 200, message = "Имя слишком длинное")
    private String firstName;

    @NotBlank(message = "Фамилия не может быть пустой")
    @Size(max = 200, message = "Фамилия слишком длинная")
    private String lastName;

}
