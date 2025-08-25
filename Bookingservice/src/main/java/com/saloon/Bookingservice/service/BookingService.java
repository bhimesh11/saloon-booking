package com.saloon.Bookingservice.service;

import com.saloon.Bookingservice.constants.BookingStatus;
import com.saloon.Bookingservice.dto.BookingRequest;
import com.saloon.Bookingservice.dto.SaloonDTO;
import com.saloon.Bookingservice.dto.ServiceDTO;
import com.saloon.Bookingservice.dto.UserDTO;
import com.saloon.Bookingservice.model.Booking;
import com.saloon.Bookingservice.model.PaymentOrder;
import com.saloon.Bookingservice.model.SaloonReport;

import java.awt.print.Book;
import java.time.LocalDate;
import java.util.*;

public interface BookingService {

    Booking createBooking(BookingRequest bookingRequest,
                          UserDTO userDTO,
                          SaloonDTO saloonDTO,
                          Set<ServiceDTO> serviceDTOSet) throws Exception;
    List<Booking> getBookingByCutomer(Long customerId) throws Exception;
    List<Booking> getBookingBySalon(Long saloonId);
    Booking getBookingById(Long id) throws Exception;
    Booking updateBooking(Long bookingId, BookingStatus status) throws Exception;
    List<Booking> getBookingsByDate(LocalDate date, Long salooId);
    SaloonReport getSaloonReport(Long saloonId);
    Booking updateBookingStatusToSuccess(PaymentOrder paymentOrder) throws Exception;
}
