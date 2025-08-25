package com.saloon.notification.mapper;

import com.saloon.notification.model.NotificationEntity;
import com.saloon.notification.payload.dto.BookingDto;
import com.saloon.notification.payload.dto.NotificationDTO;

public class NotificationMapper {

    public static NotificationDTO toDto(NotificationEntity notification, BookingDto bookingDto) {

        NotificationDTO notificationDTO = new NotificationDTO();
        notificationDTO.setId(notification.getId());
        notificationDTO.setType(notification.getType());
        notificationDTO.setRead(notification.isRead());
        notificationDTO.setBookingId(bookingDto.getId());
        notificationDTO.setDescription(notification.getDescription());
        notificationDTO.setUserId(notification.getUserId());
        notificationDTO.setSaloonId(notification.getSaloonId());
        notificationDTO.setCreated_date(notification.getCreated_date());

        return notificationDTO;
    }
}
