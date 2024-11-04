package com.habsida.moragoproject.dto;

import com.habsida.moragoproject.entities.Role;

import java.util.Set;

public class AuthResponseDTO {
    private String message;
    private Set<Role> roles;

    public AuthResponseDTO(String message, Set<Role> roles) {
        this.message = message;
        this.roles = roles;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
