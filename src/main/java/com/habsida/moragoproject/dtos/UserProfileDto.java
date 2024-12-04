package com.habsida.moragoproject.dtos;

import com.habsida.moragoproject.models.entities.User;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserProfileDto {
    private LocalDateTime createdAt;

    private Boolean isFreeCallMade;
    private LocalDateTime updatedAt;
    private User user;
}
