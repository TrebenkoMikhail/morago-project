package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.models.enums.NotificationStatus;
import com.habsida.moragoproject.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void createNotification(NotificationStatus status, String text) {
        Notification notification = new Notification();
        notification.setTitle(status);
        notification.setText(text);
        notification.setDate(LocalDateTime.now());
        notificationRepository.save(notification);
    }

    public Notification approveNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        if (notification.getTitle() == NotificationStatus.APPROVED) {
            throw new IllegalStateException("Notification is already approved");
        }

        notification.setTitle(NotificationStatus.APPROVED);
        return notificationRepository.save(notification);
    }

    public Notification rejectNotification(Long notificationId, String reason) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        if (notification.getTitle() == NotificationStatus.REJECTED) {
            throw new IllegalStateException("Notification is already rejected");
        }

        notification.setTitle(NotificationStatus.REJECTED);
        notification.setText(notification.getText() + "\nReason: " + reason);
        return notificationRepository.save(notification);
    }

    public List<Notification> getPendingNotifications() {
        return notificationRepository.findByTitle(NotificationStatus.PENDING);
    }

    public List<Notification> getNotifications() {
        return notificationRepository.findAll();
    }

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
