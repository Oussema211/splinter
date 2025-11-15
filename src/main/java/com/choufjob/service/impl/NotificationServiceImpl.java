package com.choufjob.service.impl;

import com.choufjob.dto.notification.NotificationResponse;
import com.choufjob.model.Notification;
import com.choufjob.model.User;
import com.choufjob.repository.NotificationRepository;
import com.choufjob.repository.UserRepository;
import com.choufjob.service.NotificationService;
import com.choufjob.util.SecurityUtil;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository, UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Async
    @Transactional
    public void notifyUser(Long userId, String type, String content) {
        User user = userRepository.findById(userId).orElseThrow();
        Notification notification = new Notification();
        notification.setUser(user);
        notification.setType(type);
        notification.setContent(content);
        notification.setRead(false);
        notificationRepository.save(notification);
    }

    @Override
    @Cacheable(value = "notifications")
    public Page<NotificationResponse> getUserNotifications(Pageable pageable) {
        String email = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByEmail(email).orElseThrow();
        return notificationRepository.findByUserOrderByCreatedAtDesc(user, pageable)
                .map(n -> new NotificationResponse(n.getId(), n.getType(), n.getContent(), n.isRead(), n.getCreatedAt()));
    }

    @Override
    @Transactional
    public void markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId).orElseThrow();
        notification.setRead(true);
    }
}