package com.saloon.userMicroService.model;

import com.saloon.userMicroService.domain.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long UUID;
    private String fullName;
   @NotBlank(message = "Email is Mandatory")
   @Email(message = "email should be valid")
    private String email;

    private String phoneNumber;

    @NotBlank(message = "user name should not be blank")
    private String userName;

    @NotBlank(message = "Password feild is mandatory")
    private String password;

    @NotNull(message = "role is manadatory")
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

   }
