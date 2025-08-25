package com.zosh.payment.service.payload.dto;

import java.time.LocalDateTime;

public class NotificationDTO {

    private Long id;
    private String type;
    private String description;
    private boolean isRead = false;
    private Long userId;
    private Long bookingId;
    private Long saloonId;
    private LocalDateTime created_date;
   // private BookingDto bookingDto;

    public NotificationDTO() {
    }

    public NotificationDTO(Long id, String type, String description, boolean isRead, Long userId, Long bookingId, Long saloonId, LocalDateTime created_date) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.isRead = isRead;
        this.userId = userId;
        this.bookingId = bookingId;
        this.saloonId = saloonId;
        this.created_date = created_date;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getSaloonId() {
        return saloonId;
    }

    public void setSaloonId(Long saloonId) {
        this.saloonId = saloonId;
    }

    public LocalDateTime getCreated_date() {
        return created_date;
    }

    public void setCreated_date(LocalDateTime created_date) {
        this.created_date = created_date;
    }

//    public BookingDto getBookingDto() {
//        return bookingDto;
//    }

//    public void setBookingDto(BookingDto bookingDto) {
//        this.bookingDto = bookingDto;
//    }

    @Override
    public String toString() {
        return "NotificationDTO{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", isRead=" + isRead +
                ", userId=" + userId +
                ", bookingId=" + bookingId +
                ", saloonId=" + saloonId +
                ", created_date=" + created_date +
                '}';
    }
}
