package com.habsida.moragoproject.exceptions;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
public class AppError {
    private int status;
    private String message;
    private Date timestamp;

    public AppError(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = new Date();
    }
}
