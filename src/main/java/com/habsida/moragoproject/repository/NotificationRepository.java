package com.habsida.moragoproject.repository;

import com.habsida.moragoproject.models.entities.Notification;
import com.habsida.moragoproject.models.enums.ENotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByTitle(ENotificationStatus title);

    List<Notification> findByTitleAndUserId(ENotificationStatus title, Long userId);
}
