package com.rudranonline.rudran.auth.controller;

import com.rudranonline.rudran.auth.dto.AuthResponse;
import com.rudranonline.rudran.auth.dto.LoginRequest;
import com.rudranonline.rudran.auth.dto.RegisterRequest;
import com.rudranonline.rudran.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/register")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @GetMapping
    public String login() {
        return "login";
    }

}
