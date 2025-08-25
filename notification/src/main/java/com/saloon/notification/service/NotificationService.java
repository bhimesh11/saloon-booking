package com.saloon.notification.service;

import com.saloon.notification.model.NotificationEntity;
import com.saloon.notification.payload.dto.NotificationDTO;

import java.util.List;


public interface NotificationService {

    NotificationDTO createNotification(NotificationEntity notificationDTO) throws Exception;
    List<NotificationEntity> getAllNotificationByUserId(Long userId);
    List<NotificationEntity> getAllNotificationBySaloonId(Long saloonId);
    NotificationEntity markNotificationAsRead(Long notificationId) throws Exception;


}
