package com.saloon.notification.controller;

import com.saloon.notification.mapper.NotificationMapper;
import com.saloon.notification.model.NotificationEntity;
import com.saloon.notification.payload.dto.BookingDto;
import com.saloon.notification.payload.dto.NotificationDTO;
import com.saloon.notification.service.NotificationService;
import com.saloon.notification.service.clients.BookingFeignClient;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    public NotificationController(NotificationService notificationService, BookingFeignClient bookingFeignClient) {
        this.notificationService = notificationService;
        this.bookingFeignClient = bookingFeignClient;
    }

    @PostMapping
    public ResponseEntity<NotificationDTO> createNotification(@RequestBody NotificationEntity notification) throws Exception {

        return ResponseEntity.ok(notificationService.createNotification(notification));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByUserId(@PathVariable Long userId) {

        List<NotificationEntity> notifications = notificationService.getAllNotificationByUserId(userId);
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

    @PutMapping("/{notificationId}/read")
    public ResponseEntity<NotificationDTO> markNotificationAsRead(@PathVariable long notificationId) throws Exception {

        NotificationEntity notification = notificationService.markNotificationAsRead(notificationId);
        BookingDto bookingDto = bookingFeignClient.
                getBookingById(
                notification.getBookingId()
                ).getBody();
        return ResponseEntity.ok(NotificationMapper.toDto(notification,bookingDto));
    }


}
