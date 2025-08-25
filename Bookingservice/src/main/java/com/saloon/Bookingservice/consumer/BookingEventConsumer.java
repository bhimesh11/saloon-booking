package com.saloon.Bookingservice.consumer;

import com.saloon.Bookingservice.constants.GenericConstants;
import com.saloon.Bookingservice.model.PaymentOrder;
import com.saloon.Bookingservice.service.BookingService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BookingEventConsumer {

    private final BookingService bookingService;

    public BookingEventConsumer(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @RabbitListener(queues = GenericConstants.BOOKINGQUEUE)
    public void bookingUpdateListner(PaymentOrder paymentOrder) throws Exception {
bookingService.updateBookingStatusToSuccess(paymentOrder);
    }
}
