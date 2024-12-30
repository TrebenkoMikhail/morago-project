package com.habsida.moragoproject.models;

import com.habsida.moragoproject.models.enums.Notification;

public class ApprovalNotification {
    private final Notification notification;
    private final String description;
    private final String relatedId;

    public ApprovalNotification(Notification notification, String description, String relatedId) {
        this.notification = notification;
        this.description = description;
        this.relatedId = relatedId;
    }

    public Notification getNotification() {
        return notification;
    }

    public String getDescription() {
        return description;
    }

    public String getRelatedId() {
        return relatedId;
    }
}
