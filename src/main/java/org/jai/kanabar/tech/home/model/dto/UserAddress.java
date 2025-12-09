package org.jai.kanabar.tech.home.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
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
@JsonTypeName("CreateUserRequest_address")
public class UserAddress {

    @NotNull
    @Schema(name = "line1", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("line1")
    private String line1;

    @Schema(name = "line2", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("line2")
    private String line2;

    @Schema(name = "line3", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("line3")
    private String line3;

    @NotNull
    @Schema(name = "town", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("town")
    private String town;

    @NotNull
    @Schema(name = "county", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("county")
    private String county;

    @NotNull
    @Schema(name = "postcode", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("postcode")
    private String postcode;
}