package github.romulomotadev.msproducts.dto;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msproducts.entities.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder( { "id", "sku", "name", "category", "description", "price", "active"})
public class ProductDto {

    @Schema(description = "Identificador do produto gerado automaticamente pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome do produto", example = "Processador I5 12400F")
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(description = "Descrição do produto", example = "Alto desempenho, 6 núcleos e 12 Threads")
    @NotBlank(message = "Description is required")
    private String description;

    @Schema(description = "Código do produto", example = "POD-001")
    @NotBlank(message = "SKU is required")
    private String sku;

    @Schema(description = "Valor do produto", example = "699.00")
    @Positive(message = "Price must be positive")
    private Double price;

    @Schema(description = "Indica se o produto está ativo", example = "true")
    @NotNull(message = "Active is required")
    private Boolean active;

    @Schema(description = "Categoria do produto")
    private CategoryDto category;


    public ProductDto(Product entity) {
        id = entity.getId();
        name = entity.getName();
        description = entity.getDescription();
        sku = entity.getSku();
        price = entity.getPrice();
        active = entity.getActive();

        category = new CategoryDto(entity.getCategory());
    }
}
