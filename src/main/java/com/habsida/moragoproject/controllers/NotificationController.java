package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @PostMapping("/{id}/approve")
    public ResponseEntity<Notification> approveNotification(@PathVariable Long id) {
        Notification approvedNotification = notificationService.approveNotification(id);
        return ResponseEntity.ok(approvedNotification);
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<Notification> rejectNotification(@PathVariable Long id, @RequestParam String text) {
        Notification rejectedNotification = notificationService.rejectNotification(id, text);
        return ResponseEntity.ok(rejectedNotification);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<Notification>> getPendingNotifications() {
        List<Notification> pendingNotifications = notificationService.getPendingNotifications();
        return ResponseEntity.ok(pendingNotifications);
    }
}
