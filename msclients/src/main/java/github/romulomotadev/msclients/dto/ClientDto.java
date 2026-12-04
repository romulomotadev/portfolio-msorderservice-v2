package github.romulomotadev.msclients.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msclients.entities.Address;
import github.romulomotadev.msclients.entities.Client;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@JsonPropertyOrder( { "id", "name", "email", "person", "addresses"})
public class ClientDto {

    @Schema(description = "Identificador do usuário gerado automaticamente pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    //O READ_ONLY indica na documentação que esse atributo é retornado pela API, mas não deve ser enviado no corpo da requisição.
    private Long id;

    @Schema(description = "Nome completo do cliente", example = "João da Silva")
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(description = "Endereço de e-mail do cliente", example = "joao@email.com")
    @NotBlank(message = "Email is required")
    private String email;

    @Schema(description = "Dados do documento da pessoa (CPF ou CNPJ)")
    @Valid
    private PersonDto person;

    @Schema(description = "Lista de endereços associados do cliente")
    @Valid
    private List<AddressDto> addresses = new ArrayList<>();


    public ClientDto(Client entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.email = entity.getEmail();
        this.person = new PersonDto(entity.getPerson());

        for (Address address : entity.getAddresses()) {
            this.addresses.add(new AddressDto(address));
        }
    }
}
