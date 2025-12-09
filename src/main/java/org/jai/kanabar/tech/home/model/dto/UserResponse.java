package org.jai.kanabar.tech.home.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.OffsetDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    @NotNull
    @Pattern(regexp = "^usr-[A-Za-z0-9]+$")
    @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED, pattern = "^usr-[A-Za-z0-9]+$")
    @JsonProperty("id")
    private String id;

    @NotNull
    @Schema(name = "name", example = "Test User", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("name")
    private String name;

    @NotNull
    @Valid // Validates the nested properties (line1, town, etc.) inside the address object
    @Schema(name = "address", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("address")
    private UserAddress address;

    @NotNull
    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    @Schema(name = "phoneNumber", requiredMode = Schema.RequiredMode.REQUIRED, pattern = "^\\+[1-9]\\d{1,14}$")
    @JsonProperty("phoneNumber")
    private String phoneNumber;

    @NotNull
    @Email
    @Schema(name = "email", format = "email", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("email")
    private String email;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Schema(name = "createdTimestamp", type = "string", format = "date-time", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("createdTimestamp")
    private OffsetDateTime createdTimestamp;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @Schema(name = "updatedTimestamp", type = "string", format = "date-time", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("updatedTimestamp")
    private OffsetDateTime updatedTimestamp;
}