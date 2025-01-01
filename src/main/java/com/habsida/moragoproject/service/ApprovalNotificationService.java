package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.ApprovalNotification;
import org.springframework.stereotype.Service;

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

    public void approveNotification(String relatedId) {
        approvalNotifications.removeIf(task -> task.getRelatedId().equals(relatedId));
    }

    public void rejectNotification(String relatedId) {
        approvalNotifications.removeIf(task -> task.getRelatedId().equals(relatedId));
    }

}
