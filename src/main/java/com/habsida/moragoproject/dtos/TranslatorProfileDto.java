package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TranslatorProfileDto {
    private String phone;
    private LocalDate dateOfBirth;
    private String email;
    private String levelOfKorean;
    private Set<Language> languages;
    private Set<Theme> themes;

}
