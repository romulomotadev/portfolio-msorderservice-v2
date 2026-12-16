package github.romulomotadev.msorderservice.factory;

import github.romulomotadev.msorderservice.entities.Order;
import github.romulomotadev.msorderservice.entities.OrderItem;
import github.romulomotadev.msorderservice.entities.RequestStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderFactory {

    public static Order createOrder() {

        Order order = new Order();
        order.setId(1L);
        order.setClientName("Ronaldo");
        order.setClientDocument("111.111.111-11");
        order.setCreationDate(LocalDateTime.now());
        order.setTotalValue(100.0);
        order.setRequestStatus(RequestStatus.CREATED);

        List<OrderItem> orderItems = new ArrayList<>();

        OrderItem orderItem =
                OrderItemFactory.createdOrderItem();

        orderItem.setOrder(order);
        orderItems.add(orderItem);

        order.setOrderItems(orderItems);

        return order;
    }
}
