package com.saloon.notification.consumer;

import com.saloon.notification.constants.GenericConstants;
import com.saloon.notification.model.NotificationEntity;
import com.saloon.notification.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationEventConsumer {

    private final NotificationService notificationService;

    public NotificationEventConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
@RabbitListener(queues = GenericConstants.NOTIFICATIONQUEUE)
    public void sentNotificationEventConsumer(NotificationEntity notification) throws Exception {
        notificationService.createNotification(notification);
}

}
