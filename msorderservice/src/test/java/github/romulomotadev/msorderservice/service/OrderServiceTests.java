package github.romulomotadev.msorderservice.service;

import feign.FeignException;
import github.romulomotadev.msorderservice.dto.*;
import github.romulomotadev.msorderservice.entities.Order;
import github.romulomotadev.msorderservice.entities.RequestStatus;
import github.romulomotadev.msorderservice.exception.exceptions.ResourceNotFoundException;
import github.romulomotadev.msorderservice.repository.OrderRepository;
import github.romulomotadev.msorderservice.response.ClientResponse;
import github.romulomotadev.msorderservice.response.ProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static github.romulomotadev.msorderservice.factory.ClientDataResponseDtoFactory.createClientResponseDto;
import static github.romulomotadev.msorderservice.factory.OrderFactory.createOrder;
import static github.romulomotadev.msorderservice.factory.ProductDataResponseDtoFactory.createProductResponseDto;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class OrderServiceTests {

    @InjectMocks
    private OrderService orderService;

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private ClientResponse clientResponse;
    @Mock
    private ProductResponse productResponse;


    private String documentExisting;
    private String documentNotExisting;
    private String productNameExisting;
    private String productNameNotExisting;
    private Long orderIdExisting;
    private Long orderIdNotExisting;
    private String status;
    private String nameClient;

    private PageImpl<ProductResponseDto> page;
    private PageImpl<ProductResponseDto> pageEmpty;
    private PageImpl<Order> pageOrder;
    private PageImpl<OrderDto> pageOrderDto;

    private ClientResponseDto clientResponseDto;
    private ProductResponseDto productResponseDto;
    private Order order;
    private OrderDto orderDto;
    private OrderStatusDto orderStatusDto;


    @BeforeEach
    void setUp() {

        documentExisting = "111.111.111-11";
        documentNotExisting = "222.222.222-22";
        productNameExisting = "Produto 1";
        productNameNotExisting = "Produto 2";
        orderIdExisting = 1L;
        orderIdNotExisting = 2L;
        status = "CREATED";
        nameClient = "Client 1";

        clientResponseDto = createClientResponseDto();

        productResponseDto = createProductResponseDto();
        page = new PageImpl<>(List.of(productResponseDto));

        order = createOrder();
        orderDto = new OrderDto(order);
        orderStatusDto = new OrderStatusDto(order);

        pageOrder = new PageImpl<>(List.of(order));
        pageOrderDto = new PageImpl<>(List.of(orderDto));
        pageEmpty = new PageImpl<>(List.of());
    }


    //============ GET CLIENT RESPONSE ===============//

    // BUSCA CLIENTE DOCUMENTO EXISTENTE
    @Test
    @DisplayName("getClientResponse deve retornar client response Dto quando Document existir")
    void getClientResponseShouldReturnClientResponseDtoWhenDocumentExists() {

        //PREPARAR
        when(clientResponse.findByPersonDocument(documentExisting)).thenReturn(ResponseEntity.ok(clientResponseDto));

        //EXECUTAR
        ClientDataResponseDTO response = orderService.getClientResponse(documentExisting);

        //VALIDAR
        assertEquals(response.getClientResponseDto().getId(), clientResponseDto.getId());
        assertEquals(response.getClientResponseDto().getName(), clientResponseDto.getName());
        assertEquals(response.getClientResponseDto().getPerson().getDocument(), clientResponseDto.getPerson().getDocument());
        assertEquals(response.getClientResponseDto().getAddresses().getFirst().getId(), clientResponseDto.getAddresses().getFirst().getId());
    }

    // BUSCA CLIENTE DOCUMENTO NÃO EXISTENTE
    @Test
    @DisplayName("getClientResponse deve lançar feign Client Exception quando documento não existir")
    void getClientResponseShouldThrowFeignClientExceptionWhenDocumentDoesNotExist() {

        //PREPARAR
        when(clientResponse.findByPersonDocument(documentNotExisting)).thenThrow(FeignException.FeignClientException.class);

        //EXECUTAR
        assertThrows(FeignException.FeignClientException.class,
                () -> orderService.getClientResponse(documentNotExisting));
    }


    //============ GET PRODUCT RESPONSE ===============//

    //BUSCA PRODUTO NOME EXISTENTE
    @Test
    @DisplayName("getProductResponse deve retornar product response Dto quando nome existir")
    void getProductResponseShouldReturnProductResponseDtoWhenNameExists() {

        //PREPARAR
        when(productResponse.searchProductByName(eq(productNameExisting), any(Pageable.class))).thenReturn(ResponseEntity.ok(page));
        Pageable pageable = PageRequest.of(0, 10);

        //EXECUTAR
        ProductDataResponseDTO response = orderService.getProductResponse(productNameExisting, pageable);

        //VALIDAR
        assertEquals(response.getProductResponseDto().getContent().getFirst().getId(), productResponseDto.getId());
        assertEquals(response.getProductResponseDto().getContent().getFirst().getName(), productResponseDto.getName());
        assertEquals(response.getProductResponseDto().getContent().getFirst().getDescription(), productResponseDto.getDescription());
    }

    //BUSCA PRODUTO NÃO EXISTENTE
    @Test
    @DisplayName("getProductResponse deve retornar page vazia quando não houver dados")
    void getProductResponseShouldReturnEmptyPageWhenNameDoesNotExist() {

        //PREPARAR
        when(productResponse.searchProductByName(eq(productNameNotExisting), any(Pageable.class))).thenReturn(ResponseEntity.ok(pageEmpty));
        Pageable pageable = PageRequest.of(0, 10);

        //EXECUTAR
        ProductDataResponseDTO response = orderService.getProductResponse(productNameNotExisting, pageable);

        //VALIDAR
        assertNotNull(response.getProductResponseDto());
        assertEquals(0, response.getProductResponseDto().getTotalElements());
        assertEquals(1, response.getProductResponseDto().getTotalPages());
        assertEquals(0, response.getProductResponseDto().getContent().size());
        assertTrue(response.getProductResponseDto().isEmpty());
    }


    //============ GET ORDER SERVICE ===============//

    //BUSCA ORDEM ID EXISTENTE
    @Test
    @DisplayName("findById deve retornar Order Dto quando Id existir")
    void findByIdShouldReturnOrderDtoWhenIdExists() {

        //PREPARAR
        when(orderRepository.findById(orderIdExisting)).thenReturn(Optional.of(order));

        //EXECUTAR
        OrderDto result = orderService.findById(orderIdExisting);

        //VALIDAR
        assertNotNull(result);
        assertEquals(orderDto.getId(), result.getId());
        assertEquals(orderDto.getClientName(), result.getClientName());
        assertEquals(orderDto.getOrderItem().getFirst().getId(), result.getOrderItem().getFirst().getId());
    }

    //BUSCAR ORDEM ID NÃO EXISTENTE
    @Test
    @DisplayName("findById deve lançar Resource Not Found Exception quando Order Id not exists")
    void findByIdThrowResourceNotFoundExceptionWhenOrderIdNotExistis(){

        //PREPARAR
        when(orderRepository.findById(orderIdNotExisting)).thenReturn(Optional.empty());

        //EXECUTAR
        assertThrows(ResourceNotFoundException.class,
                () -> orderService.findById(orderIdNotExisting));
    }

    //BUSCA TODAS AS ORDEM
    @Test
    @DisplayName("findAll deve retornar uma page de Order Dto quando existir ordens")
    void findAllShouldReturnPageOfOrderDtoWhenExistisOrders() {

        //PREPARAR
        when(orderRepository.findAll(any(Pageable.class))).thenReturn(pageOrder);
        Pageable pageable = PageRequest.of(0, 10);

        //EXECUTAR
        Page<OrderDto> result = orderService.findAll(pageable);

        //VERIFICA
        assertNotNull(result);
        assertEquals(pageOrderDto.getTotalElements(), result.getTotalElements());
        assertEquals(pageOrderDto.getContent().getFirst().getId(), result.getContent().getFirst().getId());
        assertEquals(pageOrderDto.getContent().getFirst().getClientName(), result.getContent().getFirst().getClientName());
    }

    //BUSCAR TODAS ORDENS QUANDO VAZIA
    @Test
    @DisplayName("findAll deve retornar page vazia quando não houver order")
    void findAllShouldReturnPageEmptyWhenNotOrder(){

        //PREPARAR
        when(orderRepository.findAll(any(Pageable.class))).thenReturn(Page.empty());
        Pageable pageable = PageRequest.of(0, 10);

        //EXECUTAR
        Page<OrderDto> result = orderService.findAll(pageable);

        //VALIDAR
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
        assertEquals(1, result.getTotalPages());
        assertEquals(0, result.getContent().size());
        assertTrue(result.isEmpty());
    }

    //BUSCAR ORDENS POR STATUS
    @Test
    @DisplayName("findByStatus deve retornar page orders dto por status")
    void findByStatusShouldReturnPageOrderDtoByStatus(){

        //PREPARAR
        when(orderRepository.searchByStatus(eq(status), any(Pageable.class))).thenReturn(pageOrder);
        Pageable pageable = PageRequest.of(0, 10);

        //EXECUTAR
        Page<OrderDto> pageResult = orderService.searchByStatus(status, pageable);

        //VALIDA
        assertNotNull(pageResult);
        assertEquals(pageResult.getContent().stream().iterator().next().getId(), orderDto.getId());
        assertEquals(pageResult.getContent().stream().iterator().next().getClientName(), orderDto.getClientName());
        assertEquals(pageResult.getContent().stream().iterator().next().getRequestStatus(), orderDto.getRequestStatus());
    }

    //BUSCAR ORDENS POR CLIENTE
    @Test
    @DisplayName("findByClient deve retornar page orders dto por nome do cliente")
    void findByClientShouldRetornPageOrderDtosByNameClient(){

        //PREPARAR
        when(orderRepository.searchByClient(eq(nameClient), any(Pageable.class))).thenReturn(pageOrder);
        Pageable pageable = PageRequest.of(0, 10);

        //EXECUTAR
        Page<OrderDto> pageResult = orderService.searchByClient(nameClient, pageable);

        //VALIDAR
        assertNotNull(pageResult);
        assertEquals(pageResult.getContent().stream().iterator().next().getId(), orderDto.getId());
        assertEquals(pageResult.getContent().stream().iterator().next().getClientName(), orderDto.getClientName());
        assertEquals(pageResult.getContent().stream().iterator().next().getRequestStatus(), orderDto.getRequestStatus());
    }


    //============ POST ===============//


    @Test
    @DisplayName("createOrder lança deve lançar Resource Not Found Exception quando documento cliente não existir")
    void createOrderShouldThrowResourceNotFoundExceptionWhenDocumentClientDoesNotExist() {

        //PREPARAR
        when(clientResponse.findByPersonDocument(anyString()))
                .thenReturn(ResponseEntity.<ClientResponseDto>ok(null));

        // EXECUTA + VERIFICA
        assertThrows(ResourceNotFoundException.class, () ->
                orderService.createOrder(orderDto)
        );

        verify(clientResponse).findByPersonDocument(anyString());
        verifyNoInteractions(productResponse, orderRepository);
    }


    //============ PUT ===============//

    @Test
    @DisplayName("updateStatus deve atualizar e retornar OrderStatusDto")
    void updateStatusShouldReturnStatusDtoWhenStatusExists() {

        // PREPARA
        order.setRequestStatus(RequestStatus.CREATED);
        orderStatusDto.setStatus(RequestStatus.PROCESSING);

        when(orderRepository.findById(orderIdExisting)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        // EXECUTA
        OrderStatusDto result = orderService.updateStatus(orderIdExisting, orderStatusDto);

        // VALIDA
        assertNotNull(result);
        assertEquals(RequestStatus.PROCESSING, result.getStatus());
        assertEquals(RequestStatus.PROCESSING, order.getRequestStatus());

        verify(orderRepository, times(1)).findById(orderIdExisting);
        verify(orderRepository, times(1)).save(order);
    }

    // ID NAO EXISTENTE
    @Test
    @DisplayName("updateStatus deve lançar exceção quando ID não existir")
    void updateStatusShouldThrowExceptionWhenIdDoesNotExist() {

        // PREPARA
        when(orderRepository.findById(orderIdNotExisting)).thenReturn(Optional.empty());

        // EXECUTA + VALIDA
        assertThrows(ResourceNotFoundException.class, () ->
                orderService.updateStatus(
                        orderIdNotExisting, orderStatusDto));

        verify(orderRepository, times(1)).findById(orderIdNotExisting);
        verify(orderRepository, never()).save(any());
    }


    //============ POST ===============//

    @Test
    @DisplayName("createOrder deve criar e retornar OrderDto com sucesso")
    void createOrderShouldReturnOrderDtoWhenDataIsValid() {

        // PREPARAR
        OrderDto request = new OrderDto();
        request.setClientDocument(documentExisting);

        OrderItemDto item = new OrderItemDto();
        item.setProductName(productNameExisting);
        item.setQuantity(2);

        request.getOrderItem().add(item);

        when(clientResponse.findByPersonDocument(documentExisting)).thenReturn(ResponseEntity.ok(clientResponseDto));
        when(productResponse.findByNameIgnoreCase(productNameExisting)).thenReturn(ResponseEntity.ok(productResponseDto));


        /*O thenAnswer() permite recuperar o objeto que o próprio service enviou ao repository.
        Dessa forma, simula a geração do ID pelo banco de dados, preservando os dados efetivamente processados pelo
        método para testar se o service realmente calculou o valor total da ordem*/
        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> {
                    Order savedOrder = invocation.getArgument(0);
                    savedOrder.setId(orderIdExisting);
                    return savedOrder;
                });

        // EXECUTAR
        OrderDto result = orderService.createOrder(request);

        // VALIDAR
        assertNotNull(result);
        assertEquals(orderIdExisting, result.getId());
        assertEquals("Ronaldo", result.getClientName());
        assertEquals(documentExisting, result.getClientDocument());
        assertEquals(RequestStatus.CREATED, result.getRequestStatus());
        assertNotNull(result.getCreationDate());

        assertEquals(1, result.getOrderItem().size());
        assertEquals(productNameExisting, result.getOrderItem().getFirst().getProductName());
        assertEquals(2, result.getOrderItem().getFirst().getQuantity());
        assertEquals(100.0, result.getOrderItem().getFirst().getUnitPrice(), 0.001);
        assertEquals(200.0, result.getTotalValue(), 0.001);

        verify(clientResponse).findByPersonDocument(documentExisting);
        verify(productResponse).findByNameIgnoreCase(productNameExisting);
        verify(orderRepository).save(any(Order.class));
    }

    // PRODUTO INEXISTENTE
    @Test
    @DisplayName("createOrder deve lançar ResourceNotFoundException quando produto não existir")
    void createOrderShouldThrowResourceNotFoundExceptionWhenProductDoesNotExist() {

        // PREPARAR
        OrderDto request = new OrderDto();
        request.setClientDocument(documentExisting);

        OrderItemDto item = new OrderItemDto();
        item.setProductName(productNameNotExisting);
        item.setQuantity(1);

        request.getOrderItem().add(item);

        when(clientResponse.findByPersonDocument(documentExisting)).thenReturn(ResponseEntity.ok(clientResponseDto));
        when(productResponse.findByNameIgnoreCase(productNameNotExisting))
                .thenReturn(ResponseEntity.<ProductResponseDto>ok(null));

        // EXECUTAR + VALIDAR
        assertThrows(ResourceNotFoundException.class,
                () -> orderService.createOrder(request));

        verify(clientResponse).findByPersonDocument(documentExisting);
        verify(productResponse).findByNameIgnoreCase(productNameNotExisting);
        verifyNoInteractions(orderRepository);
    }

    // QUANTIDADE NULA
    @Test
    @DisplayName("createOrder deve lançar IllegalArgumentException quando quantidade for nula")
    void createOrderShouldThrowIllegalArgumentExceptionWhenQuantityIsNull() {

        // PREPARAR
        OrderDto request = new OrderDto();
        request.setClientDocument(documentExisting);

        OrderItemDto item = new OrderItemDto();
        item.setProductName(productNameExisting);
        item.setQuantity(null);

        request.getOrderItem().add(item);

        when(clientResponse.findByPersonDocument(documentExisting)).thenReturn(ResponseEntity.ok(clientResponseDto));
        when(productResponse.findByNameIgnoreCase(productNameExisting)).thenReturn(ResponseEntity.ok(productResponseDto));

        // EXECUTAR + VALIDAR
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(request));

        verify(clientResponse).findByPersonDocument(documentExisting);
        verify(productResponse).findByNameIgnoreCase(productNameExisting);
        verifyNoInteractions(orderRepository);
    }

    //QUANTIDADE IGUAL A ZERO
    @Test
    @DisplayName("createOrder deve lançar IllegalArgumentException quando quantidade for zero")
    void createOrderShouldThrowIllegalArgumentExceptionWhenQuantityIsZero() {

        // PREPARAR
        OrderDto request = new OrderDto();
        request.setClientDocument(documentExisting);

        OrderItemDto item = new OrderItemDto();
        item.setProductName(productNameExisting);
        item.setQuantity(0);

        request.getOrderItem().add(item);

        when(clientResponse.findByPersonDocument(documentExisting)).thenReturn(ResponseEntity.ok(clientResponseDto));
        when(productResponse.findByNameIgnoreCase(productNameExisting)).thenReturn(ResponseEntity.ok(productResponseDto));

        // EXECUTAR + VALIDAR
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(request));

        verify(clientResponse).findByPersonDocument(documentExisting);
        verify(productResponse).findByNameIgnoreCase(productNameExisting);
        verifyNoInteractions(orderRepository);
    }

    //QUANTIDADE NEGATIVA
    @Test
    @DisplayName("createOrder deve lançar IllegalArgumentException quando quantidade for negativa")
    void createOrderShouldThrowIllegalArgumentExceptionWhenQuantityIsNegative() {

        // PREPARAR
        OrderDto request = new OrderDto();
        request.setClientDocument(documentExisting);

        OrderItemDto item = new OrderItemDto();
        item.setProductName(productNameExisting);
        item.setQuantity(-1);

        request.getOrderItem().add(item);

        when(clientResponse.findByPersonDocument(documentExisting)).thenReturn(ResponseEntity.ok(clientResponseDto));
        when(productResponse.findByNameIgnoreCase(productNameExisting)).thenReturn(ResponseEntity.ok(productResponseDto));

        // EXECUTAR + VALIDAR
        assertThrows(IllegalArgumentException.class,
                () -> orderService.createOrder(request));

        verify(clientResponse).findByPersonDocument(documentExisting);
        verify(productResponse).findByNameIgnoreCase(productNameExisting);
        verifyNoInteractions(orderRepository);
    }
}
