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
public class ListTransactionsResponse {

    @Valid
    @NotNull
    @Schema(name = "transactions", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("transactions")
    @Builder.Default // Ensures the list is initialized if you use the Builder
    private List<@Valid TransactionResponse> transactions = new ArrayList<>();
}