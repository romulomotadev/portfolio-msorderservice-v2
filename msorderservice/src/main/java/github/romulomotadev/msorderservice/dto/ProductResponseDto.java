package github.romulomotadev.msorderservice.dto;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder( { "id", "sku", "name", "description", "price", "active"})
@Schema(description = "DTO de resposta com os dados dos produtos obtidos através da integração com o microsserviço de produtos")
public class ProductResponseDto {

    @Schema(description = "Identificador do produto", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome do produto", example = "I5 12400F")
    private String name;

    @Schema(description = "Descrição detalhada do produto", example = "Alto desempenho, 6 núcleos e 12 Threads")
    private String description;

    @Schema(description = "Código único de identificação do produto (SKU)", example = "POD-001")
    private String sku;

    @Schema(description = "Preço unitário do produto", example = "699.00")
    private Double price;

    @Schema(description = "Indica se o produto está ativo", example = "true")
    private Boolean active;

}
