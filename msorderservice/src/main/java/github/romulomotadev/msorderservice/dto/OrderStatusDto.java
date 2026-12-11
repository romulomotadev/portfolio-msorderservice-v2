package github.romulomotadev.msorderservice.dto;

import github.romulomotadev.msorderservice.entities.Order;
import github.romulomotadev.msorderservice.entities.RequestStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Schema(description = "DTO responsável pela atualização e retorno do status de uma ordem de serviço")
public class OrderStatusDto {

    @Schema(description = "Status da ordem de serviço", example = "PROCESSING",
            requiredMode = Schema.RequiredMode.REQUIRED) // para indicar na documentação que o atributo é obrigatório, embora o SpringDoc normalmente já reconheça
    @NotNull(message = "Status is required")
    private RequestStatus status;


    public OrderStatusDto(Order order) {

        status = order.getRequestStatus();
    }
}
