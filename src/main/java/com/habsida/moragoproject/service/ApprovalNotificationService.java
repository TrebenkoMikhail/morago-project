package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.ApprovalNotification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ApprovalNotificationService {

    private final List<ApprovalNotification> approvalNotifications = new ArrayList<>();

    public void addTask(ApprovalNotification task) {
        approvalNotifications.add(task);
    }

    public List<ApprovalNotification> getTasks() {
        return new ArrayList<>(approvalNotifications);
    }

    public void approveNotification(LocalDateTime createdAt) {
        approvalNotifications.removeIf(task -> task.getCreatedAt().equals(createdAt));
    }

    public void rejectNotification(LocalDateTime createdAt) {
        approvalNotifications.removeIf(task -> task.getCreatedAt().equals(createdAt));
    }

}
