package com.rudranonline.rudran.auth.service;

import com.rudranonline.rudran.auth.dto.AuthResponse;
import com.rudranonline.rudran.auth.dto.RegisterRequest;
import com.rudranonline.rudran.user.entity.User;
import com.rudranonline.rudran.user.repository.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private UserRepo repo;

    public AuthService(UserRepo repo) {
        this.repo = repo;
    }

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

        User svdUser = repo.save(user);



        return AuthResponse.builder().id(svdUser.getId()).email(svdUser.getEmail()).build();
    }
}
