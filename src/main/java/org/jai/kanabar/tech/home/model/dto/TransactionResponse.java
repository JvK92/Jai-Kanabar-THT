package org.jai.kanabar.tech.home.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jai.kanabar.tech.home.model.enums.Currency;
import org.jai.kanabar.tech.home.model.enums.TransactionType;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    @NotNull
    @Pattern(regexp = "^tan-[A-Za-z0-9]+$")
    @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("id")
    private String id;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @DecimalMax(value = "10000.0")
    @Schema(name = "amount", requiredMode = Schema.RequiredMode.REQUIRED)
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

    @Schema(name = "userId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("userId")
    private String userId;

    @NotNull
    @Valid
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Schema(name = "createdTimestamp", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("createdTimestamp")
    private OffsetDateTime createdTimestamp;
}