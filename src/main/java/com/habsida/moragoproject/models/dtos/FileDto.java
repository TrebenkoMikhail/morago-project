package com.habsida.moragoproject.models.dtos;

import jakarta.persistence.Id;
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
    private String originalTitle;
    private String path;
    private String type;
    private byte[] FileBytes;
}
