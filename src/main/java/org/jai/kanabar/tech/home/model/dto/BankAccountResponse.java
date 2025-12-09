package org.jai.kanabar.tech.home.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jai.kanabar.tech.home.model.enums.AccountType;
import org.jai.kanabar.tech.home.model.enums.Currency;
import org.jai.kanabar.tech.home.model.enums.SortCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountResponse {

    @NotNull
    @Schema(name = "accountNumber", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("accountNumber")
    private String accountNumber;

    @NotNull
    @Schema(name = "sortCode", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("sortCode")
    private SortCode sortCode;

    @NotNull
    @Schema(name = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("name")
    private String name;

    @NotNull
    @Schema(name = "accountType", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("accountType")
    private AccountType accountType;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "1000000000.0") // Increased limit for realism, or keep 10000.0 if spec demands
    @Schema(name = "balance", description = "Currency amount", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("balance")
    private BigDecimal balance;

    @NotNull
    @Schema(name = "currency", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("currency")
    private Currency currency;

    @NotNull
    @Valid
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Schema(name = "createdTimestamp", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("createdTimestamp")
    private OffsetDateTime createdTimestamp;

    @NotNull
    @Valid
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Schema(name = "updatedTimestamp", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("updatedTimestamp")
    private OffsetDateTime updatedTimestamp;
}