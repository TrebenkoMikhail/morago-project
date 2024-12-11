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
public class RegistrationUserDto {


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

    @NotBlank(message = "Дата рождения не может быть пустой")
    @Size(max = 50, message = "Дата рождения слишком длинная")
    private String dateOfBirth;

    @Email(message = "Введите корректный email")
    @NotBlank(message = "Email не может быть пустым")
    @Size(min = 3, max = 255, message = "Email слишком длинный")
    private String email;

    @NotBlank(message = "Уровень языка не может быть пустым")
    @Size(max = 200, message = "Уровень слишком длинный")
    private String levelOfKorean;

    private List<String> languages;
    private List<String> themes;
}
