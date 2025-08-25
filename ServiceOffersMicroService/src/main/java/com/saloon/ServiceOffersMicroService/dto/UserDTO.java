package com.saloon.ServiceOffersMicroService.dto;

import jakarta.persistence.Embeddable;

@Embeddable
public class UserDTO {

    private Long userId;
    private String userFullName;
    private String userEmail;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long id) {
        this.userId = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String email) {
        this.userEmail = email;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String fullName) {
        this.userFullName = fullName;
    }
}

