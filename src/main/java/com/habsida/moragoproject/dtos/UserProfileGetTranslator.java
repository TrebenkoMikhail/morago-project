package com.habsida.moragoproject.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserProfileGetTranslator {
    private List<String> languages;
    private List<String> themes;
}
