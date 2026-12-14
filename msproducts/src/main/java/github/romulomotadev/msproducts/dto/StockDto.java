package github.romulomotadev.msproducts.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msproducts.entities.Product;
import github.romulomotadev.msproducts.entities.Stock;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "quantity", "minQuantity"})
public class StockDto {

    @Schema(description = "Identificador do estoque gerado automaticamente pelo banco de dados", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Quantidade de produto no estoque", example = "100")
    @NotNull(message = "Quantity is required")
    @PositiveOrZero(message = "Quantity must be zero or positive")
    private Integer quantity;

    @Schema(description = "Quantidade minima de produto no estoque", example = "10")
    @NotNull(message = "Minimum quantity is required")
    @PositiveOrZero(message = "Minimum quantity must be zero or positive")
    private Integer minQuantity;


    public StockDto(Stock entity) {
        id = entity.getId();
        quantity = entity.getQuantity();
        minQuantity = entity.getMinQuantity();
    }
}
