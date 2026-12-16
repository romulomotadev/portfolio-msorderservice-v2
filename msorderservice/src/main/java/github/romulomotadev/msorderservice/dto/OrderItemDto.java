package github.romulomotadev.msorderservice.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msorderservice.entities.OrderItem;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "productName", "quantity", "unitPrice"})
@Schema(description = "DTO responsável pelos dados dos itens de uma ordem de serviço")
public class OrderItemDto {

    @Schema(description = "Identificador do item da ordem de serviço", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome do produto", example = "I5 12400F")
    @NotBlank(message = "Product name is required")
    private String productName;

    @Schema(description = "Quantidade de unidades do produto", example = "2")
    @Positive(message = "Quantity must be positive")
    @NotNull(message = "Quantity is required")
    private Integer quantity;

    @Schema(description = "Preço unitário do produto", example = "699.00",
            accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty("unitPrice")
    @JsonAlias({"uniPrice", "unitPrice", "price"})
    private Double unitPrice;


    public OrderItemDto(OrderItem entity) {
        this.id = entity.getId();
        this.productName = entity.getProductName();
        this.quantity = entity.getQuantity();
        this.unitPrice = entity.getUniPrice();
    }

}
