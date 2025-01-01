package com.habsida.moragoproject.models;

import com.habsida.moragoproject.models.enums.Notification;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@RequiredArgsConstructor
public class ApprovalNotification {
    private final Notification notification;
    private final String description;
    private final LocalDateTime createdAt;

}
