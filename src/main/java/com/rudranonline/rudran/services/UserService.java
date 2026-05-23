package com.rudranonline.rudran.services;

import com.rudranonline.rudran.entities.User;
import com.rudranonline.rudran.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(User user){

        User u = new User();
        u.setEmail(user.getEmail());
        u.setPassword(user.getPassword());
        u.setIsActive(false);

        return userRepository.save(u);
    }
}
