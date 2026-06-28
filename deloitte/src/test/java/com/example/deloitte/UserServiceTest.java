package com.example.deloitte;

import com.example.deloitte.config.JwtUtil;
import com.example.deloitte.dto.SignupRequest;
import com.example.deloitte.exception.UserAlreadyExistsException;
import com.example.deloitte.model.User;
import com.example.deloitte.repository.UserRepository;
import com.example.deloitte.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;  // ← add @Mock

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private UserService userService;

    @Test
    void signup_savesNewUser_whenUsernameIsAvailable() {
        when(userRepository.findByUsername("alex")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("password123")).thenReturn("hashedPassword");  // ← mock encode

        userService.signup(new SignupRequest("alex", "alex@mail.com", "password123"));

        verify(userRepository).save(any(User.class));
    }

    @Test
    void signup_throwsException_whenUsernameAlreadyExists() {
        when(userRepository.findByUsername("alex")).thenReturn(Optional.of(new User()));

        assertThrows(UserAlreadyExistsException.class,
                () -> userService.signup(new SignupRequest("alex", "alex@mail.com", "password123")));
    }
}
