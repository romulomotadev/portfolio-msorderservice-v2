package github.romulomotadev.msorderservice.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "name", "email", "person", "addresses"})
@Schema(description = "DTO de resposta com os dados cadastrais do cliente")
public class ClientResponseDto {

    @Schema(description = "Identificador do cliente", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome completo do cliente", example = "João da Silva")
    private String name;

    @Schema(description = "E-mail do cliente", example = "joao.silva@example.com")
    private String email;

    @Schema(description = "Dados pessoais do cliente")
    private PersonResponseDto person;

    @Schema(description = "Lista de endereços cadastrados do cliente")
    private List<AddressResponseDto> addresses = new ArrayList<>();

}
