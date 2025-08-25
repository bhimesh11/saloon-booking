package com.zosh.payment.service.payload.dto;

import java.time.LocalDateTime;
import java.util.Set;

public class BookingRequest {

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Set<Long> serviceId;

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

    public Set<Long> getServiceId() {
        return serviceId;
    }

    public void setServiceId(Set<Long> serviceId) {
        this.serviceId = serviceId;
    }

    @Override
    public String toString() {
        return "BookingRequest{" +
                "startTime=" + startTime +
                ", endTime=" + endTime +
                ", serviceId=" + serviceId +
                '}';
    }
}
