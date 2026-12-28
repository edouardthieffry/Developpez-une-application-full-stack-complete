package com.openclassrooms.mddapi.security.services;

import com.openclassrooms.mddapi.dto.AuthResponse;
import com.openclassrooms.mddapi.dto.LoginRequest;
import com.openclassrooms.mddapi.dto.RegisterRequest;
import com.openclassrooms.mddapi.dto.UserResponse;
import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.exceptions.EmailAlreadyUsedException;
import com.openclassrooms.mddapi.exceptions.InvalidCredentialsException;
import com.openclassrooms.mddapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public AuthResponse register(RegisterRequest request){
        if (userRepository.existsByEmail(request.getEmail())){
            throw new EmailAlreadyUsedException("Cette adresse e-mail est déjà utilisée.");
        }
        User newUser = new User();
        newUser.setEmail(request.getEmail());
        newUser.setUsername(request.getName());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(newUser);

        String token = jwtService.generateToken(newUser.getEmail());
        return new AuthResponse(token);
    }
    public AuthResponse login(LoginRequest request){
        User loginUser = userRepository.findByEmail(request.getEmail())
                .orElseThrow(InvalidCredentialsException::new);
        if (!passwordEncoder.matches(request.getPassword(),loginUser.getPassword())){
            throw new InvalidCredentialsException();
        }
        String token = jwtService.generateToken(loginUser.getEmail());
        return AuthResponse.builder().token(token).build();
    }
}
