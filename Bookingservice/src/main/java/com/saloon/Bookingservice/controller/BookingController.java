package com.saloon.Bookingservice.controller;

import com.saloon.Bookingservice.constants.BookingStatus;
import com.saloon.Bookingservice.dto.*;
import com.saloon.Bookingservice.mapper.BookingMapper;
import com.saloon.Bookingservice.model.Booking;
import com.saloon.Bookingservice.model.PaymentMethod;
import com.saloon.Bookingservice.model.SaloonReport;
import com.saloon.Bookingservice.service.BookingService;
import com.saloon.Bookingservice.service.clients.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final UserfeignClient userfeignClient;
    private final SaloonFeignClient saloonFeignClient;
    private final ServiceOfferingFeignClient serviceOfferingFeignClient;
    private final CategoryFeignClient categoryFeignClient;
    private final PaymentFeignClient paymentFeignClient;


    public BookingController(BookingService bookingService, UserfeignClient userfeignClient, SaloonFeignClient saloonFeignClient, ServiceOfferingFeignClient serviceOfferingFeignClient, CategoryFeignClient categoryFeignClient, PaymentFeignClient paymentFeignClient) {
        this.bookingService = bookingService;
        this.userfeignClient = userfeignClient;
        this.saloonFeignClient = saloonFeignClient;
        this.serviceOfferingFeignClient = serviceOfferingFeignClient;
        this.categoryFeignClient = categoryFeignClient;
        this.paymentFeignClient = paymentFeignClient;
    }

    @PostMapping
    public ResponseEntity<PaymentLinkResponse> createBooking(@RequestParam Long saloonId,
                                                 @RequestBody BookingRequest booking,
    @RequestParam PaymentMethod paymentMethod,
    @RequestHeader("Authorization") String jwt) throws Exception {

        UserDTO user = userfeignClient.getUserProfile(jwt).getBody();
        SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsById(saloonId).getBody();
        if(saloonDTO.getId()==null)
        {
            throw new Exception("Saloon Not found");
        }
        Set<ServiceDTO> serviceDTOSet = serviceOfferingFeignClient.getServiceOffersBySaloonId(booking.getServiceId()).getBody();
        if(serviceDTOSet.isEmpty())
        {
            throw new Exception("Service Not Found....");
        }
        Booking createdBooking = bookingService.createBooking(booking,
                user,
                saloonDTO,
                serviceDTOSet);

        BookingDto bookingDto = BookingMapper.toDto(createdBooking);
       PaymentLinkResponse paymentLinkResponse = paymentFeignClient.createPaymentLink(bookingDto,paymentMethod,jwt).getBody();
        return new ResponseEntity<>(paymentLinkResponse, HttpStatus.CREATED);
    }

    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDto>> getBookingByCustomer( @RequestHeader("Authorization") String jwt
    ) throws Exception {
        UserDTO user =  userfeignClient.getUserProfile(jwt).getBody();
        if(user==null || user.getUserId()==null)
        {
            throw new RuntimeException("User Not found");
        }
        List<Booking> bookings = bookingService.getBookingByCutomer(user.getUserId());
        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    @GetMapping("/saloon")
    public ResponseEntity<Set<BookingDto>> getBookingBySaloon(@RequestHeader("Authorization") String jwt
    ) throws Exception {
    SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsByonwerId(jwt).getBody();
        List<Booking> bookings = bookingService.getBookingBySalon(saloonDTO.getId());
        return ResponseEntity.ok(getBookingDtos(bookings));
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long bookingId) throws Exception {
        System.out.println(bookingId);
        Booking bookings = bookingService.getBookingById(bookingId);
        return ResponseEntity.ok(BookingMapper.toDto(bookings));
    }

    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDto> updateBookingStatus(@PathVariable Long bookingId, @RequestParam BookingStatus status) throws Exception {

        Booking bookings = bookingService.updateBooking(bookingId, status);
        Set<ServiceDTO> offeringDTO = serviceOfferingFeignClient.getServiceOffersBySaloonId(bookings.getServiceId()).getBody();
        SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsById(bookings.getSaloonId()).getBody();
       // BookingDto bookingDto = BookingMapper.toDto(bookings,offeringDTO,saloonDTO,null);
        return ResponseEntity.ok(BookingMapper.toDto(bookings));
    }

    @GetMapping("/slots/saloon/{saloonId}/{bookingId}/date/{date}")
    public ResponseEntity<List<BookingSlotDto>> getBookingSlot(@PathVariable Long saloonId, @RequestParam(required = false) LocalDate date) throws Exception {
        List<Booking> bookings = bookingService.getBookingsByDate(date, saloonId);

        List<BookingSlotDto> slotsDTO = bookings.stream().map(booking -> {
            BookingSlotDto slotDto = new BookingSlotDto();
            slotDto.setEndTime(booking.getEndTime());
            slotDto.setStartTime(booking.getStartTime());
            return slotDto;
        }).collect(Collectors.toList());
        return ResponseEntity.ok(slotsDTO);
    }

    @GetMapping("/report")
    public ResponseEntity<SaloonReport> getSaloonReport( @RequestHeader("Authorization") String jwt) throws Exception {
        SaloonDTO saloonDTO = saloonFeignClient.getSaloonDetailsByonwerId(jwt).getBody();
        SaloonReport report = bookingService.getSaloonReport(saloonDTO.getId());

        return ResponseEntity.ok(report);
    }

    private Set<BookingDto> getBookingDtos(List<Booking> Booking) {
        return Booking.stream().map(booking -> {
            return BookingMapper.toDto(booking);
        }).collect(Collectors.toSet());
    }
}
