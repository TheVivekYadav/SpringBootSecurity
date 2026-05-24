package com.rudranonline.rudran.controllers;

import com.rudranonline.rudran.dto.RegisterRequest;
import com.rudranonline.rudran.dto.RegisterResponse;
import com.rudranonline.rudran.entities.User;
import com.rudranonline.rudran.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public RegisterResponse registerUser(@RequestBody RegisterRequest request) {

        return  userService.registerUser(request);

    }


}
