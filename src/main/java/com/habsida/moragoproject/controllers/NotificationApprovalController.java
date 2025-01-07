package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.service.ApprovalNotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/notifications")
public class NotificationApprovalController {
    private final ApprovalNotificationService approvalService;

    public NotificationApprovalController(ApprovalNotificationService approvalService) {
        this.approvalService = approvalService;
    }

    @GetMapping
    public List<Notification> getPendingNotifications() {
        return approvalService.getPendingNotification();
    }

    @PostMapping("/{id}/approve")
    public void approveNotification(@PathVariable Long id) {
        approvalService.approvedNotification(id);
    }

    @PostMapping("/{id}/reject")
    public void rejectNotification(@PathVariable Long id) {
        approvalService.rejectNotification(id);
    }

    @GetMapping("/rejected")
    public List<Notification> getRejectedNotifications() {
        return approvalService.getRejectedNotifications();
    }
}
