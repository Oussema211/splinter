package com.choufjob.service;

import com.choufjob.dto.notification.NotificationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificationService {
    void notifyUser(Long userId, String type, String content);
    Page<NotificationResponse> getUserNotifications(Pageable pageable);
    void markAsRead(Long notificationId);
}