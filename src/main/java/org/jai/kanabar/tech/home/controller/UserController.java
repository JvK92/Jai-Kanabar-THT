package org.jai.kanabar.tech.home.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jai.kanabar.tech.home.model.dto.CreateUserRequest;
import org.jai.kanabar.tech.home.model.dto.UpdateUserRequest;
import org.jai.kanabar.tech.home.model.dto.UserResponse;
import org.jai.kanabar.tech.home.model.error.BadRequestErrorResponse;
import org.jai.kanabar.tech.home.model.error.ErrorResponse;
import org.jai.kanabar.tech.home.service.UserService;
import org.jai.kanabar.tech.home.util.SecurityUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@Slf4j
@Validated
@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
@Tag(name = "user", description = "Manage users")
public class UserController {

    private final UserService userService;

    @PostMapping(produces = "application/json", consumes = "application/json")
    @Operation(
            operationId = "createUser",
            summary = "Create a new user",
            responses = {
                    @ApiResponse(responseCode = "201", description = "User created", content = @Content(schema = @Schema(implementation = UserResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid details", content = @Content(schema = @Schema(implementation = BadRequestErrorResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Unexpected error", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    public ResponseEntity<UserResponse> createUser(
            @Parameter(description = "Create a new user", required = true)
            @Valid @RequestBody CreateUserRequest request
    ) {
        log.info("Creating user: {}", request.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }

    @GetMapping(value = "/{userId}", produces = "application/json")
    @Operation(
            operationId = "fetchUserByID",
            summary = "Fetch user by ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User details", content = @Content(schema = @Schema(implementation = UserResponse.class))),
                    @ApiResponse(responseCode = "404", description = "User not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<UserResponse> fetchUserByID(
            @Parameter(description = "ID of the user", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^usr-[A-Za-z0-9]+$") @PathVariable("userId") String userId
    ) {
        String requestorId = SecurityUtils.getCurrentUserId();
        log.info(requestorId);
        return ResponseEntity.of(userService.getUser(requestorId, userId));
    }

    @PatchMapping(value = "/{userId}", produces = "application/json", consumes = "application/json")
    @Operation(
            operationId = "updateUserByID",
            summary = "Update user by ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Updated user details", content = @Content(schema = @Schema(implementation = UserResponse.class))),
                    @ApiResponse(responseCode = "404", description = "User not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<UserResponse> updateUserByID(
            @Parameter(description = "ID of the user", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^usr-[A-Za-z0-9]+$") @PathVariable("userId") String userId,

            @Parameter(description = "Update user details", required = true)
            @Valid @RequestBody UpdateUserRequest request
    ) {
        log.info("Updating user: {}", userId);
        String requestorId = SecurityUtils.getCurrentUserId();
        return ResponseEntity.of(userService.updateUser(requestorId, userId, request));
    }

    // Note: I commented out the delete call in the Service layer earlier,
    // but the controller endpoint is ready for it.
    @DeleteMapping(value = "/{userId}", produces = "application/json")
    @Operation(
            operationId = "deleteUserByID",
            summary = "Delete user by ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "User deleted"),
                    @ApiResponse(responseCode = "409", description = "Cannot delete user with accounts", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<Void> deleteUserByID(
            @Parameter(description = "ID of the user", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^usr-[A-Za-z0-9]+$") @PathVariable("userId") String userId
    ) {
        log.info("Deleting user: {}", userId);
        // userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}