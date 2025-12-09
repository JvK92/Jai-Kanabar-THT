package org.jai.kanabar.tech.home.model.error;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorDetail {

    @NotNull
    @Schema(name = "field", requiredMode = Schema.RequiredMode.REQUIRED, example = "email")
    @JsonProperty("field")
    private String field;

    @NotNull
    @Schema(name = "message", requiredMode = Schema.RequiredMode.REQUIRED, example = "must be a well-formed email address")
    @JsonProperty("message")
    private String message;

    @NotNull
    @Schema(name = "type", requiredMode = Schema.RequiredMode.REQUIRED, example = "validation")
    @JsonProperty("type")
    private String type;
}