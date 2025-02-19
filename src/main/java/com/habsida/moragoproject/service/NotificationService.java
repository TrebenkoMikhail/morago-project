package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.models.enums.NotificationStatus;
import com.habsida.moragoproject.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Page<Notification> getPendingNotifications() {
        return (Page<Notification>) notificationRepository.findByTitle(NotificationStatus.PENDING);
    }

    public Page<Notification> getNotifications() {
        return (Page<Notification>) notificationRepository.findAll();
    }

    public Optional<Notification> getNotificationById(Long id) {
        return notificationRepository.findById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public Notification createNotification(NotificationStatus status, String text) {
        Notification notification = new Notification();
        notification.setTitle(status);
        notification.setText(text);
        notification.setDate(LocalDateTime.now());
        return notificationRepository.save(notification);
    }

    @Transactional(rollbackFor = Exception.class)
    public Notification approveNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        if (notification.getTitle() == NotificationStatus.APPROVED) {
            throw new IllegalStateException("Notification is already approved");
        }

        notification.setTitle(NotificationStatus.APPROVED);
        return notificationRepository.save(notification);
    }

    @Transactional(rollbackFor = Exception.class)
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

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
