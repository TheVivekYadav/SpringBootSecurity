package com.rudranonline.rudran.services;

import com.rudranonline.rudran.dto.RegisterRequest;
import com.rudranonline.rudran.dto.RegisterResponse;
import com.rudranonline.rudran.entities.User;
import com.rudranonline.rudran.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public RegisterResponse registerUser(RegisterRequest request){

        User u = new User();
        u.setEmail(request.getEmail());
        u.setPassword(request.getPassword());
        u.setName(request.getName());
        u.setIsActive(false);


        User savedUser = userRepository.save(u);

        return RegisterResponse.builder().id(savedUser.getId()).name(savedUser.getName()).email(savedUser.getEmail()).build();
    }
}
