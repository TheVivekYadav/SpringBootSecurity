package com.rudranonline.rudran.auth.controller;

import com.rudranonline.rudran.auth.dto.RegisterRequest;
import com.rudranonline.rudran.auth.service.AuthService;
import com.rudranonline.rudran.user.entities.User;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/auth/register")
public class AuthController {

    private AuthService authService;

    @PostMapping
    public User register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }
}
