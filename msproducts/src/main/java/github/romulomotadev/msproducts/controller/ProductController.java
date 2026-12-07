package github.romulomotadev.msproducts.controller;

import github.romulomotadev.msproducts.dto.ProductDto;
import github.romulomotadev.msproducts.dto.ProductMinDto;
import github.romulomotadev.msproducts.service.ProductService;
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
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Gerenciamento de produtos")
public class ProductController {

    private final ProductService productService;


    //============ POST ===============//

    @Operation(
            summary = "Cadastrar novo produto",
            description = "Cadastrar novo produto no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Novo produto criado com sucesso", responseCode = "201"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody ProductMinDto productDto){
        ProductDto dto = productService.save(productDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    //============ PUT ===============//

    @Operation(
            summary = "Atualizar produto por ID.",
            description = "Atualiza um produto existente no banco de dados e retorna seus dados.",
            responses = {
                    @ApiResponse(description = "Produto atualizado com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
                    @ApiResponse(description = "Produto não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Conflito com o estado atual do recurso", responseCode = "409"),
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> update(@PathVariable Long id, @Valid @RequestBody ProductMinDto dto){
        ProductDto dtoUpdated = productService.update(id, dto);
        return ResponseEntity.ok().body(dtoUpdated);
    }

    //============ GET ===============//

    // BUSCA PRODUTO POR ID
    @Operation(
            summary = "Buscar produto por ID.",
            description = "Retorna um produto com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Produto encontrados com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Produto não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> findById(@PathVariable Long id){
        ProductDto dto = productService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    // BUSCA PRODUTO PELO CODIGO SKU
    @Operation(
            summary = "Buscar produto pelo código.",
            description = "Retorna um produto com base no código SKU informado.",
            responses = {
                    @ApiResponse(description = "Produto encontrados com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Produto não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping("/sku")
    public ResponseEntity<ProductDto> findBySku(@RequestParam String sku){
        ProductDto dto = productService.findBySku(sku);
        return ResponseEntity.ok().body(dto);
    }

    // BUSCA TODOS OS PRODUTOS
    @Operation(
            summary = "Buscar todos os produtos.",
            description = "Retorna uma page com todos produtos cadastrados.",
            responses = {
                    @ApiResponse(description = "Retorna uma página com os produtos cadastrados.", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping // @ParameterObject - Para documentação Swagger
    public ResponseEntity<Page<ProductDto>> findAll( @ParameterObject Pageable pageable){
        Page<ProductDto> dto = productService.findAll(pageable);
        return ResponseEntity.ok().body(dto);
    }

    // BUSCA TODOS PRODUTOS POR CATEGORIA
    @Operation(
            summary = "Buscar todos produtos pela categoria.",
            description = "Retorna uma page com todos produtos cadastrados na categoria.",
            responses = {
                    @ApiResponse(description = "Retorna uma página com os produtos da categoria informada.", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping("/category") // @ParameterObject - Para documentação Swagger
    public ResponseEntity<Page<ProductDto>> findProductsByCategoryName(@RequestParam String category, @ParameterObject Pageable pageable){
        Page<ProductDto> dto = productService.findProductsByCategoryName(category, pageable);
        return ResponseEntity.ok().body(dto);
    }

    // ENCONTRAR PRODUTOS POR NOME
    @Operation(
            summary = "Buscar todos produtos por parte do nome.",
            description = "Retorna uma page com todos produtos cadastrados.",
            responses = {
                    @ApiResponse(description = "Retorna uma página com os produtos que correspondem ao nome informado.", responseCode = "200"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping("/search") // @ParameterObject - Para documentação Swagger
    public ResponseEntity<Page<ProductDto>> searchProductByName(@RequestParam String name, @ParameterObject Pageable pageable){
        Page<ProductDto> dto = productService.searchProductByName(name, pageable);
        return ResponseEntity.ok().body(dto);
    }

    // BUSCA PRODUTO POR NOME
    @Operation(
            summary = "Buscar produto pelo nome.",
            description = "Retorna um produto com base no nome informado.",
            responses = {
                    @ApiResponse(description = "Produto encontrados com sucesso", responseCode = "200"),
                    @ApiResponse(description = "Produto não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping("/name")
    ResponseEntity<ProductDto> findByName(@RequestParam String name){
        ProductDto dto = productService.findByName(name);
        return ResponseEntity.ok().body(dto);
    }

    // BUSCA TODOS PRODUTOS ATIVOS OU INATIVOS
    @Operation(
            summary = "Buscar todos produtos pelo seu status.",
            description = "Retorna uma page com todos produtos cadastrados.",
            responses = {
                    @ApiResponse(description = "Retorna uma página com os produtos filtrados pelo status ativo ou inativo.", responseCode = "200"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @GetMapping("/status") // @ParameterObject - Para documentação Swagger
    public ResponseEntity<Page<ProductDto>> findAllProductsStatus(@RequestParam Boolean active, @ParameterObject Pageable pageable){
        Page<ProductDto> dto = productService.findAllProductsStatus(active, pageable);
        return ResponseEntity.ok().body(dto);
    }


    //============ DELETE ===============//

    @Operation(
            summary = "Excluir produto por ID.",
            description = "Exclui um produto com base no ID informado.",
            responses = {
                    @ApiResponse(description = "Produto excluído com sucesso", responseCode = "204"),
                    @ApiResponse(description = "Dados da requisição inválidos", responseCode = "400"),
                    @ApiResponse(description = "Produto não encontrado", responseCode = "404"),
                    @ApiResponse(description = "Autenticação ausente ou inválida", responseCode = "401"),
                    @ApiResponse(description = "Permissão insuficiente para executar a operação", responseCode = "403"),
            })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}
