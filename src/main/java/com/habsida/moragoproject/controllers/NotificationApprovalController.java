package com.habsida.moragoproject.controllers;

import com.habsida.moragoproject.models.ApprovalNotification;
import com.habsida.moragoproject.service.ApprovalNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/approvals")
public class NotificationApprovalController {
    private final ApprovalNotificationService approvalService;

    @GetMapping("/getApprovalNotifications")
    public ResponseEntity<List<ApprovalNotification>> getApprovalTasks() {
        return ResponseEntity.ok(approvalService.getTasks());
    }

    @PostMapping("/{relatedId}/approve")
    public ResponseEntity<?> approveNotification(@PathVariable LocalDateTime createdAt) {
        approvalService.approveNotification(createdAt);
        return ResponseEntity.ok("Notification approved");
    }

    @PostMapping("/{relatedId}/reject")
    public ResponseEntity<?> rejectNotification(@PathVariable LocalDateTime createdAt) {
        approvalService.rejectNotification(createdAt);
        return ResponseEntity.ok("Notification rejected");
    }
}
