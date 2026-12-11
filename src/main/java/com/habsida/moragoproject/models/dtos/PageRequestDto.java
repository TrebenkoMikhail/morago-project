package com.habsida.moragoproject.models.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageRequestDto {
    private int page = 0;
    private int size = 10;
}
