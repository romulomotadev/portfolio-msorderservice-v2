package github.romulomotadev.msorderservice.dto;

import github.romulomotadev.msorderservice.entities.Order;
import github.romulomotadev.msorderservice.entities.RequestStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderStatusDto {

    @NotNull(message = "Status is required")
    private RequestStatus status;

    public OrderStatusDto(Order order) {

        status = order.getRequestStatus();
    }
}
