package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.models.enums.NotificationType;
import com.habsida.moragoproject.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApprovalNotificationService {

    private final NotificationRepository notificationRepository;

    public ApprovalNotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void createNotification(NotificationType type, String description) {
        Notification notification = new Notification(type, description, LocalDateTime.now());
        notificationRepository.save(notification);
    }

    public List<Notification> getPendingNotification() {
        return notificationRepository.findByApprovedFalse();
    }

    public void approvedNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId).orElseThrow(() -> new IllegalArgumentException("Notification not found"));
        notification.approved();
        notificationRepository.save(notification);
    }

    public void rejectNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));
        notification.reject();
        notificationRepository.save(notification);
    }

    public List<Notification> getRejectedNotifications() {
        return notificationRepository.findByRejectedTrue();
    }
}
