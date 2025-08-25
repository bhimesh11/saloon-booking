package com.saloon.userMicroService.controller;

import com.saloon.userMicroService.payload.response.AuthResponse;
import com.saloon.userMicroService.payload.response.dto.LoginDTO;
import com.saloon.userMicroService.payload.response.dto.SignupDTO;
import com.saloon.userMicroService.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
private final AuthService authService;

@PostMapping("/signup")
public ResponseEntity<AuthResponse> signupHandler(@RequestBody SignupDTO signupDTO) throws Exception {
    AuthResponse response = authService.signup(signupDTO);
    return ResponseEntity.ok(response);
}

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginHandler(@RequestBody LoginDTO loginDTO) throws Exception {
        System.out.println(loginDTO.getUsername());
        System.out.println(loginDTO.getPassword());
        AuthResponse response = authService.login(loginDTO.getUsername(),loginDTO.getPassword());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/access-token/refresh-token/{refreshToken}")
    public ResponseEntity<AuthResponse> refreshTokenHandler(@PathVariable String refreshToken) throws Exception {

        System.out.println("Refresh token " + refreshToken);
        AuthResponse response = authService.getAccessTokenFromRefresh(refreshToken);
        return ResponseEntity.ok(response);
    }


}
