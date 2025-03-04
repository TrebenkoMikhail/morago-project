package com.habsida.moragoproject.service;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.models.enums.ENotificationStatus;
import com.habsida.moragoproject.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    @Transactional(rollbackFor = Exception.class)
    public Notification createNotification(ENotificationStatus status, String text) {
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

        if (notification.getTitle() == ENotificationStatus.APPROVED) {
            throw new IllegalStateException("Notification is already approved");
        }

        notification.setTitle(ENotificationStatus.APPROVED);
        return notificationRepository.save(notification);
    }

    @Transactional(rollbackFor = Exception.class)
    public Notification rejectNotification(Long notificationId, String reason) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Notification not found"));

        if (notification.getTitle() == ENotificationStatus.REJECTED) {
            throw new IllegalStateException("Notification is already rejected");
        }

        notification.setTitle(ENotificationStatus.REJECTED);
        notification.setText(notification.getText() + "\nReason: " + reason);
        return notificationRepository.save(notification);
    }

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }

    public List<Notification> getPendingNotifications() {
        return notificationRepository.findByTitle(ENotificationStatus.PENDING);
    }

    public List<Notification> getNotifications() {
        return notificationRepository.findAll();
    }

    public Optional<Notification> getNotificationById(Long id) {
        return notificationRepository.findById(id);
    }


}
