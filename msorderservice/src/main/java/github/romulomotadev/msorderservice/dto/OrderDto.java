package github.romulomotadev.msorderservice.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import github.romulomotadev.msorderservice.entities.Order;
import github.romulomotadev.msorderservice.entities.OrderItem;
import github.romulomotadev.msorderservice.entities.RequestStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"id", "requestStatus",  "creationDate", "clientName", "clientDocument",  "orderItems", "totalValue"})
@Schema(description = "DTO responsável pelos dados de cadastro e consulta de ordens de serviço")
public class OrderDto {

    @Schema(description = "Identificador da ordem de serviço", example = "1",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Nome completo do cliente", example = "João da Silva",
            accessMode = Schema.AccessMode.READ_ONLY)
    private String clientName;

    @Schema(description = "Documento de identificação do cliente", example = "12345678900")
    @NotBlank(message = "Client document is required")
    private String clientDocument;

    @Schema(description = "Data e horário de criação da ordem de serviço", example = "2026-12-09T10:30:00",
            accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime creationDate;

    @Schema(description = "Valor total da ordem de serviço", example = "1499.90",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Double totalValue;

    @Schema(description = "Status atual da ordem de serviço", example = "CREATED",
            accessMode = Schema.AccessMode.READ_ONLY)
    private RequestStatus requestStatus;


    @Schema(description = "Lista de produtos e suas respectivas quantidades na ordem de serviço")
    @JsonProperty("orderItems")
    @JsonAlias({"items", "orderItems", "orderItem"})
    @NotEmpty(message = "Order must contain at least one item")
    @Valid
    private List<OrderItemDto> orderItem = new ArrayList<>();


    public OrderDto(Order entity) {
        this.id = entity.getId();
        this.clientName = entity.getClientName();
        this.clientDocument = entity.getClientDocument();
        this.creationDate = entity.getCreationDate();
        this.totalValue = entity.getTotalValue();

        this.requestStatus = entity.getRequestStatus();

        if (entity.getOrderItems() != null) {
            for (OrderItem item : entity.getOrderItems()) {
                this.orderItem.add(new OrderItemDto(item));
            }
        }
    }

}
