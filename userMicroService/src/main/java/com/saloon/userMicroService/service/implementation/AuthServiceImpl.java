package com.saloon.userMicroService.service.implementation;

import com.saloon.userMicroService.model.User;
import com.saloon.userMicroService.payload.response.AuthResponse;
import com.saloon.userMicroService.payload.response.dto.SignupDTO;
import com.saloon.userMicroService.payload.response.dto.TokenResponse;
import com.saloon.userMicroService.repository.UserRepository;
import com.saloon.userMicroService.service.AuthService;
import com.saloon.userMicroService.service.KeyCloakService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final KeyCloakService keyCloakService;


    public AuthServiceImpl(UserRepository userRepository, KeyCloakService keyCloakService) {
        this.userRepository = userRepository;
        this.keyCloakService = keyCloakService;
    }

    @Override
    public AuthResponse login(String username, String password) throws Exception {
        TokenResponse tokenResponse = keyCloakService.getAdminAccessTokenResponse(username
                ,password,
                "password",
                null);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setRefresh_token(tokenResponse.getRefreshToken());
        authResponse.setJwt(tokenResponse.getAccessToken());
        authResponse.setMessage("login Sucess");
        return authResponse;
    }

    @Override
    public AuthResponse signup(SignupDTO reqSignupDTO) throws Exception {
        keyCloakService.createUser(reqSignupDTO);

        User user = new User();
        user.setUserName(reqSignupDTO.getUserName());
        user.setPassword(reqSignupDTO.getPassword());
        user.setEmail(reqSignupDTO.getEmail());
user.setFullName(reqSignupDTO.getFirstName() + " " + reqSignupDTO.getLastName());
        user.setRole(reqSignupDTO.getRole());
        user.setCreatedAt(LocalDateTime.now());
        System.out.println("Here");
userRepository.save(user);
        TokenResponse tokenResponse = keyCloakService.getAdminAccessTokenResponse(reqSignupDTO.getUserName(),reqSignupDTO.getPassword(),"password",null);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setRefresh_token(tokenResponse.getRefreshToken());
        authResponse.setJwt(tokenResponse.getAccessToken());
        authResponse.setRole(user.getRole());
        authResponse.setMessage("Registered Successfully");
        return authResponse;
    }

    @Override
    public AuthResponse getAccessTokenFromRefresh(String refreshToken) throws Exception {
        TokenResponse tokenResponse = keyCloakService.getAdminAccessTokenResponse(null,null,"refresh_token",refreshToken);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setRefresh_token(tokenResponse.getRefreshToken());
        authResponse.setJwt(tokenResponse.getAccessToken());
        authResponse.setMessage("Access Token recieved");
        return authResponse;
    }
}
