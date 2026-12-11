package github.romulomotadev.msproducts.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msproducts.entities.Category;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "name"})
public class CategoryDto {

    @Schema(description = "Identificador da categoria gerado automaticamente pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome da categoria", example = "Processador")
    @NotBlank(message = "Name is required")
    private String name;


    public CategoryDto(Category entity) {
        id = entity.getId();
        name = entity.getName();
    }
}
