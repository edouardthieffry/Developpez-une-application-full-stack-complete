package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.*;
import com.openclassrooms.mddapi.services.UserService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "View and update the authenticated user's profile")
@SecurityRequirement(name = "bearerAuth")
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
            @ApiResponse(responseCode = "200", description = "User profile returned", content = @Content(schema = @Schema(implementation = UserResponse.class), examples = @ExampleObject(value = "{\"username\":\"Alex\",\"email\":\"alex@example.com\"}"))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Authenticated user not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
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
            @ApiResponse(responseCode = "200", description = "User profile updated", content = @Content(schema = @Schema(implementation = UserResponse.class), examples = @ExampleObject(value = "{\"username\":\"Alex\",\"email\":\"alex@example.com\"}"))),
            @ApiResponse(responseCode = "400", description = "Request body is invalid", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Authenticated user not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "409", description = "Email address is already in use", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<UserResponse> updateCurrentUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Profile fields to update; omitted or blank fields are unchanged", required = true, content = @Content(schema = @Schema(implementation = UserUpdateRequest.class), examples = @ExampleObject(value = "{\"username\":\"Alex\",\"email\":\"alex@example.com\"}")))
            @Valid @RequestBody UserUpdateRequest userUpdateRequest
    ) {
        UserResponse updatedUser = userService.updateCurrentUser(userUpdateRequest);
        return ResponseEntity.ok(updatedUser);
    }
}
