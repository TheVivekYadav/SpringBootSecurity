package com.rudranonline.rudran.auth.service;

import com.rudranonline.rudran.auth.dto.AuthResponse;
import com.rudranonline.rudran.auth.dto.RegisterRequest;
import com.rudranonline.rudran.user.entities.User;
import com.rudranonline.rudran.user.repo.UserRepo;

public class AuthService {

    private UserRepo repo;

    public AuthResponse register(RegisterRequest request) {

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword("vivek@123");
        user.setDistrict(request.getDistrict());
        user.setFatherName(request.getFatherName());
        user.setMobile(request.getMobile());
        user.setPin(request.getPin());
        user.setPost(request.getPost());
        user.setVillageName(request.getVillageName());

        repo.save(user);

        AuthResponse authResponse = AuthResponse.builder

        return new AuthResponse();
    }
}
