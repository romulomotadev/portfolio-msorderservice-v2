package github.romulomotadev.msclients.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msclients.entities.Address;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


@Data
@NoArgsConstructor
@JsonPropertyOrder({ "id", "address", "zipCode", "complement"})
public class AddressDto {

    @Schema(description = "Identificador único do endereço gerado pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    //O READ_ONLY indica na documentação que esse atributo é retornado pela API, mas não deve ser enviado no corpo da requisição.
    private Long id;

    @Schema(description = "Endereço do cliente", example = "Rua das Flores, 64, Florida")
    @NotBlank(message = "Address is required")
    private String address;

    @Schema(description = "CEP do endereço", example = "30140071")
    @NotBlank(message = "ZipCode is required")
    private String zipCode;

    @Schema(description = "Complemento do endereço, como apartamento, bloco ou casa", example = "Apto 301")
    @NotBlank(message = "Complement is required")
    private String complement;

    public AddressDto(Address entity) {
        this.id = entity.getId();
        this.address = entity.getAddress();
        this.zipCode = entity.getZipCode();
        this.complement = entity.getComplement();
    }
}
