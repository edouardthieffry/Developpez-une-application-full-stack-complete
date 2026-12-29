package com.openclassrooms.mddapi.controllers;

import com.openclassrooms.mddapi.dto.ApiError;
import com.openclassrooms.mddapi.dto.SubjectResponse;
import com.openclassrooms.mddapi.services.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users/me/subscriptions")
@RequiredArgsConstructor
@Tag(name = "Subscriptions", description = "Manage subjects followed by the authenticated user")
@SecurityRequirement(name = "bearerAuth")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping
    @Operation(summary = "List my subscriptions", description = "Returns the subjects followed by the authenticated user.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Subscriptions returned", content = @Content(array = @ArraySchema(schema = @Schema(implementation = SubjectResponse.class)), examples = @ExampleObject(value = "[{\"id\":3,\"name\":\"Yoga\",\"description\":\"Practices and advice for yoga\"}]"))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Authenticated user not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<SubjectResponse>> getSubscriptions() {
        return ResponseEntity.ok(subscriptionService.getSubscriptions());
    }

    @PutMapping("/{subjectId}")
    @Operation(summary = "Follow a subject", description = "Adds the subject to the authenticated user's subscriptions. Repeating the request does not create duplicates.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Subscription created or already existed", content = @Content(array = @ArraySchema(schema = @Schema(implementation = SubjectResponse.class)), examples = @ExampleObject(value = "[{\"id\":3,\"name\":\"Yoga\",\"description\":\"Practices and advice for yoga\"}]"))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Authenticated user or subject not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<SubjectResponse>> subscribe(
            @Parameter(description = "Identifier of the subject to follow", example = "3", required = true)
            @PathVariable Long subjectId
    ) {
        return ResponseEntity.ok(subscriptionService.subscribe(subjectId));
    }

    @DeleteMapping("/{subjectId}")
    @Operation(summary = "Unfollow a subject", description = "Removes the subject from the authenticated user's subscriptions.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Subscription removed", content = @Content(array = @ArraySchema(schema = @Schema(implementation = SubjectResponse.class)), examples = @ExampleObject(value = "[{\"id\":4,\"name\":\"Spring\",\"description\":\"Spring framework\"}]"))),
            @ApiResponse(responseCode = "400", description = "The user is not subscribed to this subject", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Authenticated user or subject not found", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<SubjectResponse>> unsubscribe(
            @Parameter(description = "Identifier of the subject to unfollow", example = "3", required = true)
            @PathVariable Long subjectId
    ) {
        return ResponseEntity.ok(subscriptionService.unsubscribe(subjectId));
    }
}
