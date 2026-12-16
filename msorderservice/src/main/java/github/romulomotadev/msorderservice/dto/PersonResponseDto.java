package github.romulomotadev.msorderservice.dto;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "type", "document"})
@Schema(description = "DTO de resposta com os dados de identificação da pessoa vinculada ao cliente")
public class PersonResponseDto {

    @Schema(description = "Identificador da pessoa", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Tipo de pessoa, física ou jurídica", example = "NATURAL_PERSON")
    private String type;

    @Schema(description = "Documento de identificação da pessoa, CPF ou CNPJ", example = "12345678900")
    private String document;

}
