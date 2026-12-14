package github.romulomotadev.msproducts.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msproducts.entities.Product;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder( { "id", "sku", "name", "categoryId", "description", "price", "active"})
public class ProductMinDto {

    @Schema(description = "Identificador do produto gerado automaticamente pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome do produto", example = "I5 12400F")
    @NotBlank(message = "Name is required")
    private String name;

    @Schema(description = "Descrição do produto", example = "Alto desempenho, 6 núcleos e 12 Threads")
    @NotBlank(message = "Description is required")
    private String description;

    @Schema(description = "Código do produto", example = "POD-001")
    @NotBlank(message = "SKU is required")
    private String sku;

    @Schema(description = "Valor do produto", example = "699.00")
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;

    @Schema(description = "Indica se o produto está ativo", example = "true")
    @NotNull(message = "Active is required")
    private Boolean active;

    @Schema(description = "Id da categoria do produto", example = "1")
    @NotNull(message = "Category is required")
    @Positive(message = "Category ID must be positive")
    private Long categoryId;

    public ProductMinDto(Product entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.description = entity.getDescription();
        this.sku = entity.getSku();
        this.price = entity.getPrice();
        this.active = entity.getActive();
        this.categoryId = entity.getCategory().getId();
    }
}
