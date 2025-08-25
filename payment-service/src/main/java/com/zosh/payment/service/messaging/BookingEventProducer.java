package com.zosh.payment.service.messaging;

import com.zosh.payment.service.constants.GenericConstants;
import com.zosh.payment.service.model.PaymentOrder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component

public class BookingEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public BookingEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sentBookingUpdateEventOrder(PaymentOrder paymentOrder){
        rabbitTemplate.convertAndSend(GenericConstants.BOOKINGQUEUE,paymentOrder);

    }
}
