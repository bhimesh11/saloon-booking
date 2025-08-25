package com.saloon.notification.controller;

import com.saloon.notification.mapper.NotificationMapper;
import com.saloon.notification.model.NotificationEntity;
import com.saloon.notification.payload.dto.BookingDto;
import com.saloon.notification.payload.dto.NotificationDTO;
import com.saloon.notification.service.NotificationService;
import com.saloon.notification.service.clients.BookingFeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/notifications/saloon-owner")
public class SaloonNotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    public SaloonNotificationController(NotificationService notificationService, BookingFeignClient bookingFeignClient) {
        this.notificationService = notificationService;
        this.bookingFeignClient = bookingFeignClient;
    }

    @GetMapping("/saloon/{saloonId}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsBySaloonId(@PathVariable Long saloonId) {

        List<NotificationEntity> notifications = notificationService.getAllNotificationBySaloonId(saloonId);
        List<NotificationDTO> notificationDTOS = notifications.stream()
                .map(notification -> {
                    BookingDto bookingDto1  = null;
                    try {
                        bookingDto1 = bookingFeignClient.getBookingById(notification.getBookingId()).getBody();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return  NotificationMapper.toDto(notification,bookingDto1);
                }).collect(Collectors.toList());

        return ResponseEntity.ok(notificationDTOS);
    }

}
