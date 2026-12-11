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
@Schema(description = "DTO de resposta que encapsula os dados paginados dos produtos obtidos através da integração com o microsserviço de produtos")
public class ProductDataResponseDTO {

    @Schema(description = "Dados paginados dos produtos retornados pelo microsserviço de produtos",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Page<ProductResponseDto> productResponseDto;
}
