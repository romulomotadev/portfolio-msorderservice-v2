package github.romulomotadev.msorderservice.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "address", "zipCode", "complement"})
@Schema(description = "DTO de resposta com os dados do endereço do cliente")
public class AddressResponseDto {

    @Schema(description = "Identificador do endereço", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Endereço do cliente", example = "Rua das Flores, 64, Florida")
    private String address;

    @Schema(description = "CEP do endereço", example = "30140071")
    private String zipCode;

    @Schema(description = "Complemento do endereço", example = "Apto 301")
    private String complement;

}
