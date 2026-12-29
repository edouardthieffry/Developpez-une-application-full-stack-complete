package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.*;
import com.openclassrooms.mddapi.services.UserService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "View and update the authenticated user's profile")
public class UserController {

    private final UserService userService;

    /**
     * Récupère les informations de l'utilisateur connecté.
     *
     * @return les informations de l'utilisateur
     */
    @GetMapping("/me")
    @Operation(summary = "Get the current user", description = "Returns the profile of the authenticated user.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User profile returned"),
            @ApiResponse(responseCode = "401", description = "Authentication is required")
    })
    public ResponseEntity<UserResponse> getCurrentUser() {
        UserResponse user = userService.getCurrentUser();
        return ResponseEntity.ok(user);
    }

    /**
     * Met à jour les informations de l'utilisateur connecté.
     *
     * @param userUpdateRequest nouvelles informations à enregistrer
     * @return les informations mises à jour de l'utilisateur
     */
    @PutMapping("/me")
    @Operation(summary = "Update the current user", description = "Updates the supplied profile fields for the authenticated user.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User profile updated"),
            @ApiResponse(responseCode = "400", description = "Request validation failed"),
            @ApiResponse(responseCode = "401", description = "Authentication is required"),
            @ApiResponse(responseCode = "409", description = "Email address is already in use")
    })
    public ResponseEntity<UserResponse> updateCurrentUser(
            @Valid @RequestBody UserUpdateRequest userUpdateRequest
    ) {
        UserResponse updatedUser = userService.updateCurrentUser(userUpdateRequest);
        return ResponseEntity.ok(updatedUser);
    }
}
