package com.habsida.moragoproject.dtos;

import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class FileDto {

    @Id
    Long id;

    @NotBlank(message = "Поле не может быть пустым")
    @Size(max = 255, message = "Название слишком длинное")
    private String originalTitle;


    @NotBlank(message = "Поле не может быть пустым")
    @Size(max = 255, message = "Название слишком длинное")
    private String path;


    @NotBlank(message = "Поле не может быть пустым")
    @Size(max = 100, message = "Название слишком длинное")
    private String type;
}
