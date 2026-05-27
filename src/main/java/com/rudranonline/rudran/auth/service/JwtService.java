package com.rudranonline.rudran.auth.service;


import org.springframework.stereotype.Service;

@Service
public class JwtService {
    public String generateToken(String email) {
        return "jwt-token-for-" + email;
    }
}
