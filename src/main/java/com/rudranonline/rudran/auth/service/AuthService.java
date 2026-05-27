package com.rudranonline.rudran.auth.service;

import com.rudranonline.rudran.auth.dto.AuthResponse;
import com.rudranonline.rudran.auth.dto.RegisterRequest;
import com.rudranonline.rudran.user.Role;
import com.rudranonline.rudran.user.entity.User;
import com.rudranonline.rudran.user.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private UserRepo repo;

    public AuthService(UserRepo repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode("83189@^Aman"));
        user.setDistrict(request.getDistrict());
        user.setFatherName(request.getFatherName());
        user.setMobile(request.getMobile());
        user.setPin(request.getPin());
        user.setPost(request.getPost());
        user.setVillageName(request.getVillageName());
        user.setRole(Role.USER);

        User svdUser = repo.save(user);



        return AuthResponse.builder().id(svdUser.getId()).email(svdUser.getEmail()).build();
    }
}
