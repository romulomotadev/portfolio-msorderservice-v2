package github.romulomotadev.msorderservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Schema(description = "DTO interno responsável por receber o token de acesso retornado pelo Keycloak")
public class KeycloakTokenResponse {

    @JsonProperty("access_token")
    @Schema(description = "Token de acesso JWT emitido pelo Keycloak",
            accessMode = Schema.AccessMode.READ_ONLY)
    private String accessToken;
}
