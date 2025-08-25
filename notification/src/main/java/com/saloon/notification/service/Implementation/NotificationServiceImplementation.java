package com.saloon.notification.service.Implementation;

import com.saloon.notification.Repository.NotificationRepository;
import com.saloon.notification.mapper.NotificationMapper;
import com.saloon.notification.model.NotificationEntity;
import com.saloon.notification.payload.dto.BookingDto;
import com.saloon.notification.payload.dto.NotificationDTO;
import com.saloon.notification.service.NotificationService;
import com.saloon.notification.service.clients.BookingFeignClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service

public class NotificationServiceImplementation implements NotificationService
{
    private final NotificationRepository notificationRepository;
    private  final BookingFeignClient bookingFeignClient;


    public NotificationServiceImplementation(NotificationRepository notificationRepository, BookingFeignClient bookingFeignClient) {
        this.notificationRepository = notificationRepository;
        this.bookingFeignClient = bookingFeignClient;
    }

    @Override
    public NotificationDTO createNotification(NotificationEntity notification) throws Exception {
        notification.setCreated_date(LocalDateTime.now());
        NotificationEntity savedNotification = notificationRepository.save(notification);
        BookingDto bookingDto = bookingFeignClient.getBookingById(savedNotification.getBookingId()).getBody();

        NotificationDTO notificationDTO = NotificationMapper.toDto(
                savedNotification,
                bookingDto);

        notificationDTO.setCreated_date(LocalDateTime.now());
        return notificationDTO;
    }

    @Override
    public List<NotificationEntity> getAllNotificationByUserId(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    @Override
    public List<NotificationEntity> getAllNotificationBySaloonId(Long saloonId) {
        return notificationRepository.findBySaloonId(saloonId);

    }

    @Override
    public NotificationEntity markNotificationAsRead(Long notificationId) throws Exception {
        return notificationRepository.findById(notificationId).map(notificationEntity -> {
            notificationEntity.setRead(true);;
            return notificationRepository.save(notificationEntity);
        }).orElseThrow(() -> new Exception("Notification Not found"));
    }
}
