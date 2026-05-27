package com.rudranonline.rudran.auth.controller;

import com.rudranonline.rudran.auth.dto.AuthResponse;
import com.rudranonline.rudran.auth.dto.LoginRequest;
import com.rudranonline.rudran.auth.dto.LoginResponse;
import com.rudranonline.rudran.auth.dto.RegisterRequest;
import com.rudranonline.rudran.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/")
@AllArgsConstructor
public class AuthController {

    private AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @GetMapping("/login")
    public LoginResponse login( @Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

}
