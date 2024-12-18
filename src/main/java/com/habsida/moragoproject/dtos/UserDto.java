package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UserDto {

    @Setter
    @Getter
    private String phone;
    private String password;
    private String firstName;
    private String lastName;
    private List<Role> roles;
    private TranslatorProfile translatorProfile;

}