package github.romulomotadev.msclients.controller;

import github.romulomotadev.msclients.dto.ClientDto;
import github.romulomotadev.msclients.exception.exceptions.ResourceNotFoundException;
import github.romulomotadev.msclients.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@Tag(name = "Clients", description = "Gerenciamento de clientes")
public class ClientController {

    private final ClientService clientService;


    //================== POST ====================

    @Operation(
            summary = "Cadastrar novo cliente",
            description = "Cadastrar novo cliente no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Novo cliente criado com sucesso", responseCode = "201"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PostMapping
    public ResponseEntity<ClientDto> save(@Valid @RequestBody ClientDto clientDto) {
        ClientDto client = clientService.save(clientDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(client.getId()).toUri();
        return ResponseEntity.created(uri).body(client);
    }


    //================== GET ====================

    //BUSCA POR ID
    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar cliente por ID.",
            description = "Retorna um cliente com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Cliente encontrados com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Cliente não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    public ResponseEntity<ClientDto> findById(@PathVariable Long id) {
        ClientDto client = clientService.findById(id);
        return ResponseEntity.ok().body(client);
    }

    //BUSCA POR DOCUMENTO
    @Operation(
            summary = "Buscar cliente pelo documento.",
            description = "Retorna um cliente com base no documento informado.",
            responses = {
                    @ApiResponse(description = "Usuários encontrados com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Cliente não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping(value = "/document")
    public ResponseEntity<ClientDto> findByPersonDocument(@RequestParam String document) {
        ClientDto client = clientService.findByPersonDocument(document);
        return ResponseEntity.ok().body(client);
    }

    // BUSCAR TODOS CLIENTES
    @Operation(
            summary = "Buscar todos os clientes.",
            description = "Retorna uma lista com todos cliente cadastrados.",
            responses = {
                    @ApiResponse(description = "Lista de usuários retornada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping
    public ResponseEntity<List<ClientDto>> findAll(){
        List<ClientDto> clients = clientService.findAll();
        return ResponseEntity.ok().body(clients);
    }


    //================== DELETE ====================

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Excluir cliente por ID.",
            description = "Exclui um cliente com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Cliente excluído com sucesso", responseCode = "204"),
                    @ApiResponse(description = "Cliente não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    public ResponseEntity<ClientDto> delete(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }


    //================== PUT ====================

    @Operation(
            summary = "Atualizar cliente por ID.",
            description = "Atualiza um usuário existente no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Cliente atualizado com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Cliente não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ClientDto> update(@Valid @RequestBody ClientDto clientDto, @PathVariable Long id) {
        ClientDto client = clientService.update(clientDto, id);
        return ResponseEntity.ok().body(client);
    }

}
