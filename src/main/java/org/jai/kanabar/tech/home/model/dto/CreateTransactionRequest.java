package org.jai.kanabar.tech.home.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jai.kanabar.tech.home.model.enums.Currency;
import org.jai.kanabar.tech.home.model.enums.TransactionType;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTransactionRequest {

    @NotNull
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    @DecimalMax(value = "10000.0", message = "Amount cannot exceed 10,000")
    @Schema(name = "amount", description = "Transaction amount", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("amount")
    private BigDecimal amount;

    @NotNull
    @Schema(name = "currency", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("currency")
    private Currency currency;

    @NotNull
    @Schema(name = "type", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("type")
    private TransactionType type;

    @Schema(name = "reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("reference")
    private String reference;
}