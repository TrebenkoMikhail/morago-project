package com.habsida.moragoproject.models.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class FindTranslatorDto {

    private String language;
    private String theme;
    private int size = 10;
    private int page = 0;

    public boolean isEmpty() {
        return (language == null || language.isBlank()) &&
                (theme == null || theme.isBlank());
    }
}
