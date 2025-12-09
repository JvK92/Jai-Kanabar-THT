package org.jai.kanabar.tech.home.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListBankAccountsResponse {

    @Valid
    @NotNull
    @Schema(name = "accounts", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("accounts")
    @Builder.Default // Ensures 'new ArrayList<>()' runs even when using .builder()
    private List<@Valid BankAccountResponse> accounts = new ArrayList<>();
}