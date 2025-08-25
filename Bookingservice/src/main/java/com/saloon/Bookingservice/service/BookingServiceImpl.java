package com.saloon.Bookingservice.service;

import com.saloon.Bookingservice.constants.BookingStatus;
import com.saloon.Bookingservice.dto.BookingRequest;
import com.saloon.Bookingservice.dto.SaloonDTO;
import com.saloon.Bookingservice.dto.ServiceDTO;
import com.saloon.Bookingservice.dto.UserDTO;
import com.saloon.Bookingservice.model.Booking;
import com.saloon.Bookingservice.model.PaymentOrder;
import com.saloon.Bookingservice.model.SaloonReport;
import com.saloon.Bookingservice.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepositpory;

    public BookingServiceImpl(BookingRepository bookingRepositpory) {
        this.bookingRepositpory = bookingRepositpory;
    }

    @Override
    public Booking createBooking(BookingRequest bookingRequest,
                                 UserDTO userDTO,
                                 SaloonDTO saloonDTO,
                                 Set<ServiceDTO> serviceDTOSet) throws Exception {
        int totalDuration = serviceDTOSet.stream().mapToInt(ServiceDTO::getDuration).sum();
        LocalDateTime bookingStartTime = bookingRequest.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        Boolean isSlotAvailable = isTimeSlotAvailable(saloonDTO, bookingStartTime, bookingEndTime);
        int totalPrice = serviceDTOSet.stream().mapToInt(ServiceDTO::getPrice).sum();

        Set<Long> idList = serviceDTOSet.stream().map(ServiceDTO::getId).collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(userDTO.getUserId());
        newBooking.setSaloonId(saloonDTO.getId());
        newBooking.setServiceId(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        bookingRepositpory.save(newBooking);

        return newBooking;
    }

    public Boolean isTimeSlotAvailable(SaloonDTO saloonDTO, LocalDateTime BookingStartTime,
                                       LocalDateTime BookingEndTime) throws Exception {

        List<Booking> existingBookings = getBookingBySalon(saloonDTO.getId());
        LocalDateTime saloonOpenTime = saloonDTO.getOpenTime().atDate(BookingStartTime.toLocalDate());
        LocalDateTime saloonCloseTime = saloonDTO.getCloseTime().atDate(BookingStartTime.toLocalDate());

        if (BookingStartTime.isBefore(saloonOpenTime)
                || BookingStartTime.isAfter(saloonCloseTime)) {
            throw new Exception("Booking time must be within saloons working hours");
        }
        for (Booking existingBooking : existingBookings) {
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();
            LocalDateTime existingBookingEndTIme = existingBooking.getEndTime();
            if (BookingStartTime.isBefore(existingBookingEndTIme) && BookingEndTime.isAfter(existingBookingStartTime)
                    || BookingStartTime.isEqual(existingBookingStartTime)
                    || BookingEndTime.isEqual(existingBookingEndTIme)) {
                throw new Exception("Slot not available,choose diffrent times");
            }
        }
        return true;
    }

    @Override
    public List<Booking> getBookingByCutomer(Long customerId) throws Exception {
        return bookingRepositpory.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingBySalon(Long saloonId) {
        return bookingRepositpory.findBySaloonId(saloonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {
        Booking booking = bookingRepositpory.findById(id).orElseThrow(() -> new RuntimeException("Booking not found with id: " + id) );
        if (booking == null) {
            throw new Exception("Booking not found");
        }
        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus status) throws Exception {
        Booking booking = getBookingById(bookingId);
        booking.setStatus(status);
        return bookingRepositpory.save(booking);
    }

    @Override
    public List<Booking> getBookingsByDate(LocalDate date, Long salooId) {
        List<Booking> allBooking = getBookingBySalon(salooId);
        if (date == null) {
            return allBooking;
        }
        return allBooking.stream().filter(booking -> isSameDate(booking.getStartTime(), date) ||
                isSameDate(booking.getEndTime(), date)).collect(Collectors.toList());
    }

    private boolean isSameDate(LocalDateTime dateTime, LocalDate date) {
        return dateTime.toLocalDate().isEqual(date);
    }

    @Override
    public SaloonReport getSaloonReport(Long saloonId) {

        List<Booking> bookings = getBookingBySalon(saloonId);
        int totalEarnings = bookings.stream().mapToInt(Booking::getTotalPrice)
                .sum();
        Integer totalBooking = bookings.size();

        List<Booking> cancelledBooking = bookings.stream().filter(booking ->
                booking.getStatus().equals(BookingStatus.CANCELLED)).collect(Collectors.toList());
        Double totalRefund = cancelledBooking.stream().mapToDouble(Booking::getTotalPrice).sum();

        SaloonReport saloonReport = new SaloonReport();
        saloonReport.setSaloonId(saloonId);
        saloonReport.setCancelledBookings(cancelledBooking.size());
        saloonReport.setTotalBookings(totalBooking);
        saloonReport.setTotalEarnings(totalEarnings);
        saloonReport.setTotalRefund(totalRefund);


        return saloonReport;
    }

    @Override
    public Booking updateBookingStatusToSuccess(PaymentOrder paymentOrder) throws Exception {
        Booking existingBooking = getBookingById(paymentOrder.getBookingId());
        existingBooking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepositpory.save(existingBooking);
    }
}
