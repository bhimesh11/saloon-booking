package com.saloon.Bookingservice.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingSlotDto {

private LocalDateTime startTime;
private LocalDateTime endTime;

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return "BookingSlotDto{" +
                "startTime=" + startTime +
                ", endTime=" + endTime +
                '}';
    }
}
