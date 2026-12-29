package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.AuthResponse;
import com.openclassrooms.mddapi.dto.ApiError;
import com.openclassrooms.mddapi.dto.LoginRequest;
import com.openclassrooms.mddapi.dto.RegisterRequest;
import com.openclassrooms.mddapi.security.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Account registration and login")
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
  @Operation(summary = "Register an account", description = "Creates an account and returns a JWT access token.")
  @ApiResponses({
      @ApiResponse(responseCode = "201", description = "Account created; JWT returned"),
      @ApiResponse(responseCode = "400", description = "Request body is invalid", content = @Content(schema = @Schema(implementation = ApiError.class))),
      @ApiResponse(responseCode = "409", description = "Email address is already in use", content = @Content(schema = @Schema(implementation = ApiError.class))),
      @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
  })
  public ResponseEntity<AuthResponse> register(
      @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Display name, email and password", required = true, content = @Content(schema = @Schema(implementation = RegisterRequest.class)))
      @Valid @RequestBody RegisterRequest request) {
    return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(authService.register(request));
  }

  /**
   * Vérifie les identifiants reçus en JSON et retourne un JWT en cas de succès.
   * Cette route est publique afin de permettre l'authentification.
   *
   * @param request identifiants de connexion
   * @return la réponse contenant le jeton d'authentification
   */
  @PostMapping("/login")
  @Operation(summary = "Log in", description = "Authenticates an account and returns a JWT access token.")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Authentication succeeded; JWT returned"),
      @ApiResponse(responseCode = "400", description = "Request body is invalid", content = @Content(schema = @Schema(implementation = ApiError.class))),
      @ApiResponse(responseCode = "401", description = "Email or password is invalid", content = @Content(schema = @Schema(implementation = ApiError.class))),
      @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
  })
  public ResponseEntity<AuthResponse> login(
      @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Account email and password", required = true, content = @Content(schema = @Schema(implementation = LoginRequest.class)))
      @Valid @RequestBody LoginRequest request) {
    return ResponseEntity.ok(authService.login(request));
  }
}
