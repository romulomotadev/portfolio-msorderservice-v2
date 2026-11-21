package github.romulomotadev.msorderservice.repository;

import github.romulomotadev.msorderservice.entities.Order;
import github.romulomotadev.msorderservice.entities.OrderItem;
import github.romulomotadev.msorderservice.factory.OrderFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@DataJpaTest
public class OrderRepositoryTests {

    //================== DEPENDÊNCIAS ==================

    @Autowired
    private OrderRepository orderRepository;

    //================== ATRIBUTOS ==================

    private Order order;
    private Pageable pageable;

    //================== INICIALIZAÇÃO ==================

    @BeforeEach
    void setUp() {

        // FACTORY
        order = OrderFactory.createOrder();

        order.setId(null);

        // PREPARA OS ITENS PARA PERSISTÊNCIA
        for (OrderItem orderItem : order.getOrderItems()) {

            orderItem.setId(null);
            orderItem.setOrder(order);
        }

        // PERSISTE ORDER E SEUS ITENS
        order = orderRepository.saveAndFlush(order);

        // PAGINAÇÃO
        pageable = PageRequest.of(0, 10);
    }

    //================== GET ==================

    // BUSCA ORDENS POR STATUS EXISTENTE
    @Test
    @DisplayName("Busca por status deve retornar ordens quando status existente")
    void findByStatusShouldReturnOrdersWhenStatusExists(){

        //PREPARAR
        String status = "CREATED";

        //EXECUTAR
        Page<Order> result = orderRepository.findByStatus(status, pageable);

        //VALIDAÇÃO
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(result.getContent().getFirst().getRequestStatus(), order.getRequestStatus());
        Assertions.assertEquals(result.getContent().getFirst().getId(), order.getId());
        Assertions.assertEquals(result.getContent().getFirst().getClientName(), order.getClientName());
        Assertions.assertEquals(result.getContent().getFirst().getOrderItems().getFirst().getId(), order.getOrderItems().getFirst().getId());
        Assertions.assertEquals(result.getContent().getFirst().getTotalValue(), order.getTotalValue());
    }

    // BUSCA ORDER POR STATUS INEXISTENTE
    @Test
    @DisplayName("Busca ordens por status deve retorna page vagia quando status não existir")
    void findByStatusShouldReturnEmptyPageWhenStatusDoesNotExist(){

        //PREPARAR
        String status = "NonExistentStatus";

        //EXECUTAR
        Page<Order> result = orderRepository.findByStatus(status, pageable);

        //VALIDAÇÃO
        Assertions.assertTrue(result.isEmpty());
    }

    // BUSCA ORDEM POR NOME DO CLIENTE
    @Test
    @DisplayName("Busca por cliente dever retornar ordem quando cliente existir")
    void findByClientShouldReturnOrdersWhenClientExists(){

        //PREPARAR
        String client = order.getClientName();

        //EXECUTAR
        Page<Order> result = orderRepository.findByClient(client, pageable);

        //VALIDAÇÃO
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(result.getContent().getFirst().getId(), order.getId());
        Assertions.assertEquals(result.getContent().getFirst().getClientName(), order.getClientName());
        Assertions.assertEquals(result.getContent().getFirst().getOrderItems().getFirst().getId(), order.getOrderItems().getFirst().getId());
        Assertions.assertEquals(result.getContent().getFirst().getTotalValue(), order.getTotalValue());
    }

    // BUSCA ORDEM POR NOME DO CLIENTE INEXISTENTE
    @Test
    @DisplayName("Busca por cliente deve retorna page vagia quando client não existir")
    void findByClientShouldReturnEmptyPageWhenClientDoesNotExist(){

        //PREPARAR
        String client = "NonExistentClient";

        //EXECUTAR
        Page<Order> result = orderRepository.findByClient(client, pageable);

        //VALIDAÇÃO
        Assertions.assertTrue(result.isEmpty());
    }

    // BUSCA ORDER POR NOME DO CLIENTE IGNORANDO MINUSCULAS E MAIÚSCULAS
    @Test
    @DisplayName("Busca order por nome do cliente ignorando maiúsculas e minusculas")
    void findByClientShouldIgnoreCaseAndMatchPartialName(){

        //PREPARAR
        String client = "iEnTe 1";

        //EXECUTAR
        Page<Order> result = orderRepository.findByClient(client, pageable);

        //VALIDAÇÃO
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(result.getContent().getFirst().getId(), order.getId());
        Assertions.assertEquals(result.getContent().getFirst().getClientName(), order.getClientName());
        Assertions.assertEquals(result.getContent().getFirst().getOrderItems().getFirst().getId(), order.getOrderItems().getFirst().getId());
        Assertions.assertEquals(result.getContent().getFirst().getTotalValue(), order.getTotalValue());
    }

}
