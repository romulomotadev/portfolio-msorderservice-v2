package github.romulomotadev.msproducts.controller;

import github.romulomotadev.msproducts.dto.StockDto;
import github.romulomotadev.msproducts.service.StockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
@Tag(name = "Stocks", description = "Gerenciamento de estoque")
public class StockController {

    private final StockService stockService;

    //============ UPDATE ===============//

    //UPDATE STOCK
    @Operation(
            summary = "Atualizar estoque por ID.",
            description = "Atualiza um estoque existente no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Estoque atualizado com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Estoque não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PutMapping(value = "/{id}")
    public ResponseEntity <StockDto> updateStock(@PathVariable Long id, @Valid @RequestBody StockDto stockDto) {
        StockDto dto = stockService.update(stockDto, id);
        return ResponseEntity.ok(dto);
    }


    //============ GET ===============//

    // STOCK DO PRODUTO
    @Operation(
            summary = "Buscar estoque por ID.",
            description = "Retorna um estoque com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Estoque encontrado com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Estoque não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping(value = "/{id}")
    public ResponseEntity<StockDto> findById(@PathVariable Long id) {
        StockDto dto = stockService.findById(id);
        return ResponseEntity.ok(dto);
    }

    // TODOS OS STOCKS
    @Operation(
            summary = "Buscar todos os estoques.",
            description = "Retorna uma lista com todo os estoque cadastrado.",
            responses = {
                    @ApiResponse(description = "Lista de estoques retornada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping
    public ResponseEntity<List<StockDto>> findAll() {
        List<StockDto> dto = stockService.findAll();
        return ResponseEntity.ok(dto);
    }
}
