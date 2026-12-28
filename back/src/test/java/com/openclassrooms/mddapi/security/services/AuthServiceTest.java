package com.openclassrooms.mddapi.security.services;

import com.github.dockerjava.api.exception.UnauthorizedException;
import com.openclassrooms.mddapi.dto.AuthResponse;
import com.openclassrooms.mddapi.dto.LoginRequest;
import com.openclassrooms.mddapi.dto.RegisterRequest;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.UserRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JWTService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void registerSavesEncodedUserAndReturnsToken() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Jane Smith");
        request.setEmail("jane@mdd.com");
        request.setPassword("plain-password");

        when(passwordEncoder.encode("plain-password")).thenReturn("encoded-password");
        when(jwtService.generateToken("jane@mdd.com")).thenReturn("generated-token");

        AuthResponse response = authService.register(request);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());
        User savedUser = userCaptor.getValue();
        assertEquals("Jane Smith", savedUser.getUsername());
        assertEquals("jane@mdd.com", savedUser.getEmail());
        assertEquals("encoded-password", savedUser.getPassword());
        assertEquals("generated-token", response.token());
        verify(userRepository).existsByEmail("jane@mdd.com");
        verify(jwtService).generateToken("jane@mdd.com");
    }

    @Test
    void loginWithValidCredentialsReturnsToken() {
        LoginRequest request = new LoginRequest();
        request.setEmail("jane@mdd.com");
        request.setPassword("plain-password");

        User user = new User();
        user.setEmail("jane@mdd.com");
        user.setPassword("encoded-password");
        when(userRepository.findByEmail("jane@mdd.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("plain-password", "encoded-password")).thenReturn(true);
        when(jwtService.generateToken("jane@mdd.com")).thenReturn("generated-token");

        AuthResponse response = authService.login(request);

        assertEquals("generated-token", response.token());
        verify(passwordEncoder).matches("plain-password", "encoded-password");
        verify(jwtService).generateToken("jane@mdd.com");
    }

    @Test
    void loginWithInvalidPasswordThrowsUnauthorizedException() {
        LoginRequest request = new LoginRequest();
        request.setEmail("jane@mdd.com");
        request.setPassword("wrong-password");

        User user = new User();
        user.setEmail("jane@mdd.com");
        user.setPassword("encoded-password");
        when(userRepository.findByEmail("jane@mdd.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong-password", "encoded-password")).thenReturn(false);

        assertThrows(UnauthorizedException.class, () -> authService.login(request));
        verify(jwtService, never()).generateToken("jane@mdd.com");
    }
}
