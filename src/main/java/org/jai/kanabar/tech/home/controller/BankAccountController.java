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
import org.jai.kanabar.tech.home.model.dto.BankAccountResponse;
import org.jai.kanabar.tech.home.model.dto.CreateBankAccountRequest;
import org.jai.kanabar.tech.home.model.dto.ListBankAccountsResponse;
import org.jai.kanabar.tech.home.model.dto.UpdateBankAccountRequest;
import org.jai.kanabar.tech.home.model.error.BadRequestErrorResponse;
import org.jai.kanabar.tech.home.model.error.ErrorResponse;
import org.jai.kanabar.tech.home.service.BankAccountService;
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
@RequestMapping("/v1/accounts")
@RequiredArgsConstructor
@Tag(name = "account", description = "Manage bank accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    @PostMapping(produces = "application/json", consumes = "application/json")
    @Operation(
            operationId = "createAccount",
            summary = "Create a new bank account",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Account created", content = @Content(schema = @Schema(implementation = BankAccountResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid details", content = @Content(schema = @Schema(implementation = BadRequestErrorResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Unexpected error", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<BankAccountResponse> createAccount(
            @Parameter(description = "Create a new bank account", required = true)
            @Valid @RequestBody CreateBankAccountRequest request
    ) {
        log.info("Creating account: {}", request.getName());
        String userId = SecurityUtils.getCurrentUserId();
        log.info("Current user: {}", userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(bankAccountService.createAccount(userId, request));
    }

    @GetMapping(produces = "application/json")
    @Operation(
            operationId = "listAccounts",
            summary = "List accounts",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of accounts", content = @Content(schema = @Schema(implementation = ListBankAccountsResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Unexpected error", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<ListBankAccountsResponse> listAccounts() {
        String requesterId = SecurityUtils.getCurrentUserId();
        return ResponseEntity.ok(bankAccountService.getAllAccountsForUserId(requesterId));
    }

    @GetMapping(value = "/{accountNumber}", produces = "application/json")
    @Operation(
            operationId = "fetchAccountByAccountNumber",
            summary = "Fetch account by account number",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Account details", content = @Content(schema = @Schema(implementation = BankAccountResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Account not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<BankAccountResponse> fetchAccountByAccountNumber(
            @Parameter(description = "Account number", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^01\\d{6}$") @PathVariable("accountNumber") String accountNumber
    ) {
        String requesterId = SecurityUtils.getCurrentUserId();
        return ResponseEntity.ok(bankAccountService.getAccountForUserId(requesterId, accountNumber));
    }

    @PatchMapping(value = "/{accountNumber}", produces = "application/json", consumes = "application/json")
    @Operation(
            operationId = "updateAccountByAccountNumber",
            summary = "Update account by account number",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Updated account details", content = @Content(schema = @Schema(implementation = BankAccountResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Account not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<BankAccountResponse> updateAccountByAccountNumber(
            @Parameter(description = "Account number", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^01\\d{6}$") @PathVariable("accountNumber") String accountNumber,

            @Parameter(description = "Update details", required = true)
            @Valid @RequestBody UpdateBankAccountRequest request
    ) {
        return ResponseEntity.ok(bankAccountService.updateAccount(accountNumber, request));
    }

    @DeleteMapping(value = "/{accountNumber}", produces = "application/json")
    @Operation(
            operationId = "deleteAccountByAccountNumber",
            summary = "Delete account by account number",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Account deleted"),
                    @ApiResponse(responseCode = "404", description = "Account not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<Void> deleteAccountByAccountNumber(
            @Parameter(description = "Account number", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^01\\d{6}$") @PathVariable("accountNumber") String accountNumber
    ) {
        log.info("Deleting account: {}", accountNumber);
        return ResponseEntity.noContent().build();
    }
}