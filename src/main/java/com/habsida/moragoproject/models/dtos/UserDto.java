package com.habsida.moragoproject.models.dtos;

import com.habsida.moragoproject.models.entities.Role;
import com.habsida.moragoproject.models.entities.TranslatorProfile;
import com.habsida.moragoproject.models.entities.UserProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UserDto {

    private String phone;
    private String password;
    private String firstName;
    private String lastName;
    private Set<Role> roles;
    private BigDecimal balance;
    private TranslatorProfile translatorProfile;
    private UserProfile userProfile;
}