package github.romulomotadev.msorderservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "DTO de resposta que encapsula os dados do cliente obtidos através da integração com o microsserviço de clientes")
public class ClientDataResponseDTO {

    @Schema(description = "Dados do cliente retornados pelo microsserviço de clientes",
            accessMode = Schema.AccessMode.READ_ONLY)
    private ClientResponseDto clientResponseDto;
}
