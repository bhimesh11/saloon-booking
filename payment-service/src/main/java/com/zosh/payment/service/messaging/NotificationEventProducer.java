package com.zosh.payment.service.messaging;

import com.zosh.payment.service.constants.GenericConstants;
import com.zosh.payment.service.payload.dto.NotificationDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationEventProducer {
    private final RabbitTemplate    rabbitTemplate;

    public NotificationEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendNotification(Long bookingId, Long UserId, Long SaloonId){

        NotificationDTO notificationDTO = new NotificationDTO();
        notificationDTO.setBookingId(bookingId);
        notificationDTO.setUserId(UserId);
        notificationDTO.setSaloonId(SaloonId);
        notificationDTO.setDescription("New Booking got confirmed");
        notificationDTO.setType(GenericConstants.BOOKINGTYPE);
        rabbitTemplate.convertAndSend(GenericConstants.NOTIFICATIONQUEUE,notificationDTO);
    }
}
