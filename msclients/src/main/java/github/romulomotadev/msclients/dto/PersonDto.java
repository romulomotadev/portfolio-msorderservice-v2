package github.romulomotadev.msclients.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msclients.entities.Client;
import github.romulomotadev.msclients.entities.Person;
import github.romulomotadev.msclients.entities.Type;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder( { "id", "type", "document"})
public class PersonDto {

    @Schema(description = "Identificador único do documento gerado pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    //O READ_ONLY indica na documentação que esse atributo é retornado pela API, mas não deve ser enviado no corpo da requisição.
    private Long id;

    @Schema(description = "Tipo de pessoa: física ou jurídica", example = "NATURAL_PERSON")
    private Type type;

    @Schema(description = "Número do documento do usuário, podendo ser CPF ou CNPJ", example = "12345678900")
    @NotBlank(message = "Document is required")
    private String document;

    public PersonDto(Person entity) {
        this.id = entity.getId();
        this.type = entity.getType();
        this.document = entity.getDocument();
    }
}
