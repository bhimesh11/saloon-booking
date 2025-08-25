package com.saloon.userMicroService.service;

import com.saloon.userMicroService.payload.response.AuthResponse;
import com.saloon.userMicroService.payload.response.dto.SignupDTO;

public interface AuthService {
    AuthResponse login(String username,String password) throws Exception;
    AuthResponse signup(SignupDTO reqSignupDTO) throws Exception;
    AuthResponse getAccessTokenFromRefresh(String refreshToken) throws Exception;

}
