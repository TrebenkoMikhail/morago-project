package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.entities.Language;
import com.habsida.moragoproject.models.entities.Theme;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TranslatorProfileDto {
    private String dateOfBirth;
    private String email;
    private String levelOfKorean;
    private List<Language> languages;
    private List<Theme> themes;

}
