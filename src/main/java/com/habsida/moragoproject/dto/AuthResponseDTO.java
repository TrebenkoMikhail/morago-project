package com.habsida.moragoproject.dto;

import java.util.List;

public class AuthResponseDTO {
    private String message;
    private List<String> roles;

    public AuthResponseDTO(String message, List<String> roles) {
        this.message = message;
        this.roles = roles;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
