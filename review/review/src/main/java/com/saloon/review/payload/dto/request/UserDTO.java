package com.saloon.review.payload.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserDTO {

    @JsonProperty("uuid")
    private Long userId;
    @JsonProperty("fullName")
    private String userFullName;
    @JsonProperty("email")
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

