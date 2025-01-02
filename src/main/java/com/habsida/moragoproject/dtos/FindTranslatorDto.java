package com.habsida.moragoproject.dtos;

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
    private int size;
    private int page;

}
