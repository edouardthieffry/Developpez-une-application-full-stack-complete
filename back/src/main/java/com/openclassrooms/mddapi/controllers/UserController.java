package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.*;
import com.openclassrooms.mddapi.services.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Récupère les informations de l'utilisateur connecté.
     *
     * @return les informations de l'utilisateur
     */
    @GetMapping("/me")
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
    public ResponseEntity<UserResponse> updateCurrentUser(
            @RequestBody UserUpdateRequest userUpdateRequest
    ) {
        UserResponse updatedUser = userService.updateCurrentUser(userUpdateRequest);
        return ResponseEntity.ok(updatedUser);
    }
}
