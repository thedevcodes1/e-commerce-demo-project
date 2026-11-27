package com.online.auth_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

<<<<<<< HEAD
=======
import com.online.auth_service.dto.LoginRequest;
import com.online.auth_service.dto.LoginResponse;
>>>>>>> 9d923f525467e317f0f6143b7203d3c147fac9a0
import com.online.auth_service.dto.RegisterRequest;
import com.online.auth_service.dto.UserResponse;
import com.online.auth_service.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }
<<<<<<< HEAD
}
=======
    
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
>>>>>>> 9d923f525467e317f0f6143b7203d3c147fac9a0
