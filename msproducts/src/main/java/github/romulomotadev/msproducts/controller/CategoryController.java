package github.romulomotadev.msproducts.controller;

import github.romulomotadev.msproducts.dto.CategoryDto;
import github.romulomotadev.msproducts.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
@Tag(name = "Category", description = "Gerenciamento de categorias")
public class CategoryController {

    private final CategoryService categoryService;


    //============ POST ===============//

    @Operation(
            summary = "Cadastrar nova categoria",
            description = "Cadastrar novo categoria no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Categoria criada com sucesso", responseCode = "201"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PostMapping
    public ResponseEntity<CategoryDto> save(@Valid @RequestBody CategoryDto categoryDto) {
        CategoryDto dto = categoryService.save(categoryDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }


    //============ GET ===============//

    //BUSCA POR ID
    @Operation(
            summary = "Buscar categoria por ID.",
            description = "Retorna uma categoria com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Categoria encontrada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Categoria não encontrada", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping(value = "/{id}")
    public ResponseEntity<CategoryDto> findById(@PathVariable Long id){
        CategoryDto dto = categoryService.findById(id);
        return ResponseEntity.ok(dto);
    }

    //ENCONTRAR CATEGORIA POR NOME
    @Operation(
            summary = "Buscar categorias por nome.",
            description = "Retorna uma lista de categorias que correspondem ao nome informado.",
            responses = {
                    @ApiResponse(description = "Lista de categorias retornada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping(value = "/search")
    public ResponseEntity<List<CategoryDto>> searchByName(@RequestParam String name){
        List<CategoryDto> dto = categoryService.searchByName(name);
        return ResponseEntity.ok(dto);
    }

    //BUSCAR TODAS CATEGORIAS
    @Operation(
            summary = "Buscar todas as categorias.",
            description = "Retorna uma lista com todos categorias cadastrados.",
            responses = {
                    @ApiResponse(description = "Lista de categorias retornada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping
    public ResponseEntity<List<CategoryDto>> findAll(){
        List<CategoryDto> dto = categoryService.findAll();
        return ResponseEntity.ok(dto);
    }


    //============ PUT ===============//

    @Operation(
            summary = "Atualizar categoria por ID.",
            description = "Atualiza uma categoria existente no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Categoria atualizada com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Categoria não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PutMapping(value = "/{id}")
    public ResponseEntity<CategoryDto> update(@PathVariable Long id,@Valid @RequestBody CategoryDto categoryDto){
        CategoryDto dto = categoryService.update(id, categoryDto);
        return ResponseEntity.ok(dto);
    }


    //============ DELETE ===============//

    @Operation(
            summary = "Excluir categoria por ID.",
            description = "Exclui uma categoria com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Categoria excluída com sucesso", responseCode = "204"),
                    @ApiResponse(description = "Categoria não encontrada", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            })
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
