package com.rudranonline.rudran.auth.service;

import com.rudranonline.rudran.auth.dto.*;
import com.rudranonline.rudran.user.AccountStatus;
import com.rudranonline.rudran.user.Role;
import com.rudranonline.rudran.user.entity.User;
import com.rudranonline.rudran.user.repository.UserRepo;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@AllArgsConstructor
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private UserRepo repo;
    private AuthenticationManager authenticationManager;
    private final JwtService jwtService;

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
        user.setAccountStatus(AccountStatus.PENDING_PAYMENT);

        User svdUser = repo.save(user);



        return AuthResponse.builder().id(svdUser.getId()).email(svdUser.getEmail()).build();
    }

    public LoginResponse login(@Valid  @RequestBody LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        UserDetails user =  (UserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(user.getUsername());

        return LoginResponse.builder().token(token).message("Login Success").build();
    }

    public Profile getProfile() {

        return null;
    }

}
