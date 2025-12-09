package org.jai.kanabar.tech.home.model.error;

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
public class BadRequestErrorResponse {

    @NotNull
    @Schema(name = "message", requiredMode = Schema.RequiredMode.REQUIRED, example = "Validation failed")
    @JsonProperty("message")
    private String message;

    @Valid
    @NotNull
    @Schema(name = "details", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("details")
    @Builder.Default
    private List<@Valid ErrorDetail> details = new ArrayList<>();
}