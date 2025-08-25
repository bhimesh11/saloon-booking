package com.saloon.Bookingservice.mapper;

import com.saloon.Bookingservice.dto.BookingDto;
import com.saloon.Bookingservice.model.Booking;

public class BookingMapper {

  public static BookingDto toDto(Booking booking) {
      BookingDto bookingDto = new BookingDto();
      bookingDto.setId(booking.getId());
      bookingDto.setCustomerId(booking.getCustomerId());
      bookingDto.setStatus(booking.getStatus());
      bookingDto.setEndTime(booking.getEndTime());
      bookingDto.setStartTime(booking.getStartTime());
      bookingDto.setSaloonId(booking.getSaloonId());
      bookingDto.setServiceId(booking.getServiceId());
      bookingDto.setTotalPrice(booking.getTotalPrice());
      return bookingDto;
  }
}
