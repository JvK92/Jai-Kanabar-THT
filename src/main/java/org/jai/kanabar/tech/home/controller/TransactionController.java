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
import org.jai.kanabar.tech.home.model.dto.CreateTransactionRequest;
import org.jai.kanabar.tech.home.model.dto.ListTransactionsResponse;
import org.jai.kanabar.tech.home.model.dto.TransactionResponse;
import org.jai.kanabar.tech.home.model.error.BadRequestErrorResponse;
import org.jai.kanabar.tech.home.model.error.ErrorResponse;
import org.jai.kanabar.tech.home.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Validated
@RestController
@RequestMapping("/v1/accounts/{accountNumber}/transactions")
@RequiredArgsConstructor
@Tag(name = "transaction", description = "Manage transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping(produces = "application/json", consumes = "application/json")
    @Operation(
            operationId = "createTransaction",
            summary = "Create a transaction",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Transaction created", content = @Content(schema = @Schema(implementation = TransactionResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid details", content = @Content(schema = @Schema(implementation = BadRequestErrorResponse.class))),
                    @ApiResponse(responseCode = "422", description = "Insufficient funds", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = "500", description = "Unexpected error", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<TransactionResponse> createTransaction(
            @Parameter(description = "Account number", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^01\\d{6}$") @PathVariable("accountNumber") String accountNumber,

            @Parameter(description = "Transaction details", required = true)
            @Valid @RequestBody CreateTransactionRequest request
    ) {
        log.info("Processing transaction for account: {}", accountNumber);
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.createTransaction(accountNumber, request));
    }

    @GetMapping(produces = "application/json")
    @Operation(
            operationId = "listAccountTransaction",
            summary = "List transactions for an account",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of transactions", content = @Content(schema = @Schema(implementation = ListTransactionsResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Account not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<ListTransactionsResponse> listAccountTransaction(
            @Parameter(description = "Account number", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^01\\d{6}$") @PathVariable("accountNumber") String accountNumber
    ) {
        // Updated to use the method filtering by account number
        return ResponseEntity.ok(transactionService.getTransactionsByAccount(accountNumber));
    }

    @GetMapping(value = "/{transactionId}", produces = "application/json")
    @Operation(
            operationId = "fetchAccountTransactionByID",
            summary = "Fetch transaction by ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Transaction details", content = @Content(schema = @Schema(implementation = TransactionResponse.class))),
                    @ApiResponse(responseCode = "404", description = "Transaction not found", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
            },
            security = {@SecurityRequirement(name = "bearerAuth")}
    )
    public ResponseEntity<TransactionResponse> fetchAccountTransactionByID(
            @Parameter(description = "Account number", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^01\\d{6}$") @PathVariable("accountNumber") String accountNumber,

            @Parameter(description = "Transaction ID", required = true, in = ParameterIn.PATH)
            @Pattern(regexp = "^tan-[A-Za-z0-9]+$") @PathVariable("transactionId") String transactionId
    ) {
        return ResponseEntity.ok(transactionService.getTransaction(transactionId));
    }
}