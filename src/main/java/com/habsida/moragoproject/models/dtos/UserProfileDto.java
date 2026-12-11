package com.habsida.moragoproject.models.dtos;

import com.habsida.moragoproject.models.entities.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserProfileDto {
    private LocalDateTime createdAt;
    private Boolean isFreeCallMade;
    private LocalDateTime updatedAt;
    private User user;
}
