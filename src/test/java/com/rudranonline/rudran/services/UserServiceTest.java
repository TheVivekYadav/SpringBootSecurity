package com.rudranonline.rudran.services;

import com.rudranonline.rudran.entities.User;
import com.rudranonline.rudran.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

//@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

//    @Mock
//    private UserRepository userRepository;
//
//    @InjectMocks
//    private UserService userService;
//
//    @Test
//    void shouldRegisterUser(){
//        User user = new User();
//
//        user.setName("Rudran");
//        user.setPassword("rudran");
//        user.setEmail("vivek@gmail.com");
//        user.setIsActive(true);
//
//        when(userRepository.save(any(User.class))).thenReturn(user);
//
//        User savedUser = userService.registerUser(user);
//
//        assertNotNull(savedUser);
//        assertEquals("vivek@gmail.com", savedUser.getEmail());
//
//        verify(userRepository, times(1))
//                .save(any(User.class));
//
//    }
}
