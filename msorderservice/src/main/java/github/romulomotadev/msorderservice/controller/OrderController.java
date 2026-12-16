package github.romulomotadev.msorderservice.controller;

import github.romulomotadev.msorderservice.dto.ClientDataResponseDTO;
import github.romulomotadev.msorderservice.dto.OrderDto;
import github.romulomotadev.msorderservice.dto.OrderStatusDto;
import github.romulomotadev.msorderservice.dto.ProductDataResponseDTO;
import github.romulomotadev.msorderservice.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Gerenciamento de ordens de serviço")
public class OrderController {

    private final OrderService orderService;


    //============ GET ===============//

    // RESPONSE CLIENT
    @Operation(
            summary = "Buscar cliente pelo documento",
            description = "Retorna os dados do cliente com base no documento informado, através da integração com o microsserviço de clientes.",
            responses = {
                    @ApiResponse(description = "Cliente encontrado com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Parâmetro obrigatório não informado", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Cliente não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Falha na comunicação com o microsserviço de clientes", responseCode = "502"),
                    @ApiResponse(description = "Microsserviço de clientes indisponível", responseCode = "503"),
                    @ApiResponse(description = "Tempo limite de comunicação excedido", responseCode = "504")
            })
    @GetMapping("/document")
    public ResponseEntity<ClientDataResponseDTO> clienteResponse(
            @RequestParam("document") String document){
        ClientDataResponseDTO clientResponseDto = orderService.getClientResponse(document);
        return ResponseEntity.ok(clientResponseDto);
    }

    // RESPONSE PRODUCT
    @Operation(
            summary = "Buscar produtos pelo nome",
            description = "Retorna os produtos de forma paginada com base no nome informado, através da integração com o microsserviço de produtos.",
            responses = {
                    @ApiResponse(description = "Consulta realizada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Parâmetro obrigatório ausente ou inválido", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Falha na integração com o microsserviço de produtos", responseCode = "502"),
                    @ApiResponse(description = "Microsserviço de produtos indisponível", responseCode = "503"),
                    @ApiResponse(description = "Tempo limite de comunicação excedido", responseCode = "504")
            })
    @GetMapping("/search")
    public ResponseEntity<ProductDataResponseDTO> searchProductByName(
            @RequestParam("name") String name, Pageable pageable){
        ProductDataResponseDTO productResponseDto = orderService.getProductResponse(name, pageable);
        return ResponseEntity.ok(productResponseDto);
    }

    // BUSCA POR ID
    @Operation(
            summary = "Buscar ordem de serviço pelo ID",
            description = "Retorna os dados da ordem de serviço com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Ordem de serviço encontrada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "ID informado inválido", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Ordem de serviço não encontrada", responseCode = "404")
            })
    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> findById(@PathVariable("id") Long id){
        OrderDto orderDto = orderService.findById(id);
        return ResponseEntity.ok(orderDto);
    }

    // BUSCA TODOS
    @Operation(
            summary = "Listar todas as ordens de serviço",
            description = "Retorna uma lista paginada de ordens de serviço cadastradas.",
            responses = {
                    @ApiResponse(description = "Consulta realizada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403")
            })
    @GetMapping
    public ResponseEntity<Page<OrderDto>> findAll(@ParameterObject Pageable pageable){
        Page<OrderDto> orderDtoPage = orderService.findAll(pageable);
        return ResponseEntity.ok(orderDtoPage);
    }

    // BUSCAR TODAS ORDENS POR STATUS
    @Operation(
            summary = "Buscar ordens de serviço pelo status",
            description = "Retorna uma lista paginada de ordens de serviço filtradas pelo status informado.",
            responses = {
                    @ApiResponse(description = "Consulta realizada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Status ausente ou inválido", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403")
            })
    @GetMapping("/status")
    public ResponseEntity<Page<OrderDto>> findByStatus(@RequestParam("status") String status, @ParameterObject Pageable pageable){
        Page<OrderDto> orderDtoPage = orderService.searchByStatus(status, pageable);
        return ResponseEntity.ok(orderDtoPage);
    }

    // BUSCA ORDENS PELO NOME DO CLIENTE
    @Operation(
            summary = "Buscar ordens de serviço pelo nome do cliente",
            description = "Retorna uma lista paginada de ordens de serviço filtradas pelo nome do cliente informado.",
            responses = {
                    @ApiResponse(description = "Consulta realizada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Parâmetro obrigatório não informado", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403")
            })
    @GetMapping("/clientName")
    public ResponseEntity<Page<OrderDto>> findByClient(@RequestParam("clientName") String clientName, @ParameterObject Pageable pageable){
        Page<OrderDto> orderDtoPage = orderService.searchByClient(clientName, pageable);
        return ResponseEntity.ok(orderDtoPage);
    }


    //============ POST ===============//

    @Operation(
            summary = "Cadastrar ordem de serviço",
            description = "Cadastra uma nova ordem de serviço, utilizando a integração com os microsserviços de clientes e produtos.",
            responses = {
                    @ApiResponse(description = "Ordem de serviço cadastrada com sucesso", responseCode = "201"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Cliente ou produto não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Conflito ou violação de integridade dos dados", responseCode = "409"),
                    @ApiResponse(description = "Falha na integração com os microsserviços", responseCode = "502"),
                    @ApiResponse(description = "Microsserviço dependente indisponível", responseCode = "503"),
                    @ApiResponse(description = "Tempo limite de comunicação excedido", responseCode = "504")
            })
    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@Valid @RequestBody OrderDto orderDto){
        OrderDto dto = orderService.createOrder(orderDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    //============ PUT ===============//

    @PutMapping("/{id}/status")
    @Operation(
            summary = "Atualizar status da ordem de serviço",
            description = "Atualiza o status de uma ordem de serviço existente com base no ID e no novo status informado.",
            responses = {
                    @ApiResponse(description = "Status da ordem de serviço atualizado com sucesso", responseCode = "200"),
                    @ApiResponse(description = "ID, status ou dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Ordem de serviço não encontrada", responseCode = "404")
            })
    public ResponseEntity<OrderStatusDto> updateOrderStatus(@PathVariable Long id , @Valid @RequestBody OrderStatusDto orderStatusDto){
        OrderStatusDto dto = orderService.updateStatus(id, orderStatusDto);
        return ResponseEntity.ok().body(dto);
    }

}
