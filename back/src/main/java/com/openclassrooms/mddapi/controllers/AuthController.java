package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.AuthResponse;
import com.openclassrooms.mddapi.dto.LoginRequest;
import com.openclassrooms.mddapi.dto.RegisterRequest;
import com.openclassrooms.mddapi.dto.UserResponse;
import com.openclassrooms.mddapi.security.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  /**
   * Crée un compte à partir d'un corps JSON validé et retourne immédiatement son JWT.
   * Cette route est publique afin qu'un nouvel utilisateur puisse s'inscrire.
   *
   * @param request données nécessaires à la création du compte
   * @return la réponse contenant le jeton d'authentification
   */
  @PostMapping("/register")
  public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
    return ResponseEntity.ok(authService.register(request));
  }

  /**
   * Vérifie les identifiants reçus en JSON et retourne un JWT en cas de succès.
   * Cette route est publique afin de permettre l'authentification.
   *
   * @param request identifiants de connexion
   * @return la réponse contenant le jeton d'authentification
   */
  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
    return ResponseEntity.ok(authService.login(request));
  }
}
